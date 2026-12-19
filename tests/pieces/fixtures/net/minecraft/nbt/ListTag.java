package net.minecraft.nbt;

import java.util.ArrayList;
import java.util.List;

public class ListTag implements Tag {
    private final List<Tag> items = new ArrayList<>();

    public boolean add(Tag tag) { return items.add(tag); }
    public int size() { return items.size(); }
    public boolean isEmpty() { return items.isEmpty(); }
    public CompoundTag getCompound(int i) { return (CompoundTag) items.get(i); }
    public double getDouble(int i) { return items.get(i) instanceof DoubleTag d ? d.value() : 0.0; }
}
