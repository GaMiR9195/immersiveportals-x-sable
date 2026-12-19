"""Возвращает названия групп graphify после `graphify update`.

graphify при пересборке сбрасывает названия у групп, состав которых поменялся,
и ставит вместо них имя из кода (например "Override"). Этот скрипт:
  1. хранит архив: название -> какие узлы были в группе (graphify-out/names-archive.json);
  2. группам без нормального названия даёт старое название из архива,
     если состав группы в основном совпадает;
  3. перестраивает отчёт и graph.html (graphify cluster-only --no-label).

Запуск:  python tools/graphify_keep_names.py          (сразу)
         python tools/graphify_keep_names.py --wait   (дождаться, пока хук пересоберёт граф)
"""
import json, os, subprocess, sys, time
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / 'graphify-out'
GRAPH = OUT / 'graph.json'
LABELS = OUT / '.graphify_labels.json'
PENDING = OUT / '.graphify_labels.pending.json'
ARCHIVE = OUT / 'names-archive.json'
GRAPHIFY = Path.home() / '.local' / 'bin' / ('graphify.exe' if os.name == 'nt' else 'graphify')


def load(p, default):
    try:
        return json.loads(p.read_text(encoding='utf-8'))
    except Exception:
        return default


def save(p, data):
    raw = json.dumps(data, ensure_ascii=False).encode('utf-8')
    tmp = p.with_suffix(p.suffix + '.tmp')
    with open(tmp, 'wb') as f:
        for off in range(0, len(raw), 16 << 20):
            f.write(raw[off:off + (16 << 20)])
    os.replace(tmp, p)


def wait_for_rebuild(timeout=900):
    start = GRAPH.stat().st_mtime if GRAPH.exists() else 0
    end = time.time() + timeout
    while time.time() < end:
        time.sleep(5)
        if GRAPH.exists() and GRAPH.stat().st_mtime != start:
            last = GRAPH.stat().st_mtime
            time.sleep(15)  # ждём, пока запись закончится
            if GRAPH.stat().st_mtime == last:
                return True
    return False


def main():
    if '--wait' in sys.argv and not wait_for_rebuild():
        print('[keep-names] граф не пересобрался, выходим')
        return
    g = load(GRAPH, None)
    if not g:
        print('[keep-names] нет graph.json')
        return
    labels = load(LABELS, {})
    pending = load(PENDING, {})
    archive = load(ARCHIVE, {})

    members = defaultdict(set)
    for n in g['nodes']:
        members[n['community']].add(n['id'])

    # 1. Нормальные названия (включая вписанные вручную поверх pending) -> в архив.
    hand_named = [k for k in list(pending) if k in labels and labels[k] != pending[k]]
    for k in hand_named:
        pending.pop(k, None)
    curated = {int(k): v for k, v in labels.items() if int(k) in members and k not in pending}
    for cid, name in curated.items():
        archive[name] = sorted(members[cid])

    # 2. Группам без названия ищем старое название.
    used = set(curated.values())
    lost = [c for c in members if c not in curated]
    pairs = []
    for cid in lost:
        cur = members[cid]
        for name, ids in archive.items():
            if name in used:
                continue
            inter = len(cur & set(ids))
            if inter and inter / len(cur) >= 0.5 and inter / len(ids) >= 0.2:
                pairs.append((inter / len(cur), cid, name))
    restored = {}
    for score, cid, name in sorted(pairs, reverse=True):
        if cid in restored or name in used:
            continue
        restored[cid] = name
        used.add(name)

    for cid, name in restored.items():
        labels[str(cid)] = name
        pending.pop(str(cid), None)
        curated[cid] = name
        archive[name] = sorted(members[cid])

    graph_dirty = False
    for n in g['nodes']:
        cid = n['community']
        if cid in curated and n.get('community_name') != curated[cid]:
            n['community_name'] = curated[cid]
            graph_dirty = True

    if restored or hand_named or graph_dirty:
        save(LABELS, labels)
        save(PENDING, pending)
        if graph_dirty:
            save(GRAPH, g)
        subprocess.run([str(GRAPHIFY), 'cluster-only', str(ROOT), '--no-label'], cwd=ROOT)
    save(ARCHIVE, archive)

    still = [c for c in members if str(c) not in labels or str(c) in pending]
    print(f'[keep-names] восстановлено: {len(restored)}; без названия осталось: {len(still)}')
    for c in still[:20]:
        print(f'  группа {c}: {pending.get(str(c), "?")}')


if __name__ == '__main__':
    main()
