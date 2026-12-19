package net.minecraft.core;

public record BlockPos(int x, int y, int z) {
    public int getX() { return x; }
    public int getY() { return y; }
    public int getZ() { return z; }

    public long asLong() {
        return ((long) x & 0x3FFFFFFL) << 38 | ((long) z & 0x3FFFFFFL) << 12 | ((long) y & 0xFFFL);
    }
}
