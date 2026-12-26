package ipl.sable;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * TEMPORARY lag probe (remove this class and every {@code IplLagProbe} call).
 *
 * <p>Accumulates timed spans and event counts per server tick and per client frame. A tick or frame
 * slower than the spike threshold is written, with its breakdown, to {@code logs/ipl-lag.log} and
 * the game log; the time no span covers is printed as {@code unaccounted}.
 */
public final class IplLagProbe {
    private static final Logger LOG = LoggerFactory.getLogger("ipl-lag-probe");
    private static final long SERVER_SPIKE_NANOS = 90_000_000L;
    private static final long CLIENT_SPIKE_NANOS = 80_000_000L;
    private static final Path FILE = Path.of(System.getProperty("user.dir"), "logs", "ipl-lag.log");

    private static final Window SERVER = new Window("server tick", SERVER_SPIKE_NANOS);
    private static final Window CLIENT = new Window("client frame", CLIENT_SPIKE_NANOS);

    private IplLagProbe() {}

    public static long now() {
        return System.nanoTime();
    }

    /** Adds the time since {@code start} to span {@code name}. */
    public static void span(boolean client, String name, long start) {
        (client ? CLIENT : SERVER).span(name, System.nanoTime() - start);
    }

    public static void spanNanos(boolean client, String name, long nanos) {
        (client ? CLIENT : SERVER).span(name, nanos);
    }

    public static void count(boolean client, String name, long amount) {
        (client ? CLIENT : SERVER).count(name, amount);
    }

    /** Reports the current tick or frame and the next {@code following} ones whatever their length. */
    public static void forceReport(boolean client, int following) {
        Window window = client ? CLIENT : SERVER;
        synchronized (window) {
            window.forced = Math.max(window.forced, following + 1);
        }
    }

    /** Once per server tick: reports the previous tick if it was a spike. */
    public static void serverTick(int tick) {
        SERVER.watch(Thread.currentThread());
        SERVER.boundary("tick " + tick);
    }

    /** Once per rendered frame: reports the previous frame if it was a spike. */
    public static void clientFrame() {
        CLIENT.watch(Thread.currentThread());
        CLIENT.boundary("");
    }

    /** Stacks of a watched thread are sampled once its tick or frame runs longer than this. */
    private static final long SAMPLE_AFTER_NANOS = 55_000_000L;
    private static final long SAMPLE_PERIOD_MILLIS = 4L;
    private static final int STACK_DEPTH = 28;
    private static final int TOP_STACKS = 4;
    private static final int TOP_FRAMES = 14;

    static {
        Thread sampler = new Thread(IplLagProbe::sampleLoop, "ipl-lag-probe-sampler");
        sampler.setDaemon(true);
        sampler.start();
    }

    private static void sampleLoop() {
        while (true) {
            try {
                Thread.sleep(SAMPLE_PERIOD_MILLIS);
            } catch (InterruptedException e) {
                return;
            }
            SERVER.sampleIfLong();
            CLIENT.sampleIfLong();
        }
    }

    private static boolean jdk(StackTraceElement e) {
        String c = e.getClassName();
        return c.startsWith("java.") || c.startsWith("jdk.") || c.startsWith("sun.") || c.startsWith("com.sun.");
    }

    private static final class Window {
        volatile Thread thread;
        volatile long liveStart;
        /** Sampled stack (innermost first) -> hits, and innermost non-JDK frame -> hits. */
        final Map<String, int[]> stacks = new java.util.HashMap<>();
        final Map<String, int[]> frames = new java.util.HashMap<>();
        int samples;
        final String kind;
        final long threshold;
        /** name -> {calls, nanos, max nanos} */
        final Map<String, long[]> spans = new LinkedHashMap<>();
        final Map<String, long[]> counts = new LinkedHashMap<>();
        long start;
        int forced;

        Window(String kind, long threshold) {
            this.kind = kind;
            this.threshold = threshold;
        }

        void watch(Thread t) {
            thread = t;
        }

        void sampleIfLong() {
            Thread t = thread;
            long begin = liveStart;
            if (t == null || begin == 0L || System.nanoTime() - begin < SAMPLE_AFTER_NANOS) return;
            StackTraceElement[] trace = t.getStackTrace();
            if (trace.length == 0) return;
            StringBuilder key = new StringBuilder();
            String own = null;
            for (int i = 0; i < Math.min(STACK_DEPTH, trace.length); i++) {
                if (own == null && !jdk(trace[i])) own = trace[i].toString();
                key.append("\n      at ").append(trace[i]);
            }
            synchronized (this) {
                if (liveStart != begin) return;
                samples++;
                stacks.computeIfAbsent(key.toString(), k -> new int[1])[0]++;
                frames.computeIfAbsent(own == null ? trace[0].toString() : own, k -> new int[1])[0]++;
            }
        }

        synchronized void span(String name, long nanos) {
            long[] s = spans.computeIfAbsent(name, k -> new long[3]);
            s[0]++;
            s[1] += nanos;
            s[2] = Math.max(s[2], nanos);
        }

        synchronized void count(String name, long amount) {
            counts.computeIfAbsent(name, k -> new long[1])[0] += amount;
        }

        synchronized void boundary(String label) {
            long now = System.nanoTime();
            long length = start == 0L ? 0L : now - start;
            if (length >= threshold || (forced > 0 && length > 0L)) report(label, length);
            if (forced > 0) forced--;
            spans.clear();
            counts.clear();
            stacks.clear();
            frames.clear();
            samples = 0;
            start = now;
            liveStart = now;
        }

        private void report(String label, long length) {
            StringBuilder line = new StringBuilder(String.format(Locale.ROOT, "%s [IPL-LAG] %s %s %.1fms |",
                LocalTime.now(), kind, label, length / 1.0e6));
            long covered = 0L;
            for (Map.Entry<String, long[]> e : spans.entrySet()) {
                long[] s = e.getValue();
                if (!e.getKey().contains("/")) covered += s[1];
                line.append(String.format(Locale.ROOT, " %s=%dx/%.1fms/max%.1fms", e.getKey(), s[0], s[1] / 1.0e6, s[2] / 1.0e6));
            }
            line.append(String.format(Locale.ROOT, " | unaccounted~%.1fms |", Math.max(0L, length - covered) / 1.0e6));
            for (Map.Entry<String, long[]> e : counts.entrySet()) line.append(' ').append(e.getKey()).append('=').append(e.getValue()[0]);
            if (samples > 0) {
                line.append(String.format(Locale.ROOT, "%n  stack samples=%d (every %dms after %dms)%n  hottest own frames:",
                    samples, SAMPLE_PERIOD_MILLIS, SAMPLE_AFTER_NANOS / 1_000_000L));
                frames.entrySet().stream().sorted((a, b) -> b.getValue()[0] - a.getValue()[0]).limit(TOP_FRAMES)
                    .forEach(e -> line.append(String.format(Locale.ROOT, "%n    %3d  %s", e.getValue()[0], e.getKey())));
                stacks.entrySet().stream().sorted((a, b) -> b.getValue()[0] - a.getValue()[0]).limit(TOP_STACKS)
                    .forEach(e -> line.append(String.format(Locale.ROOT, "%n  stack x%d:", e.getValue()[0])).append(e.getKey()));
            }
            String text = line.toString();
            LOG.warn(text);
            try {
                Files.createDirectories(FILE.getParent());
                Files.writeString(FILE, text + System.lineSeparator(), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (IOException ignored) {
                // The game log still has the line.
            }
        }
    }
}
