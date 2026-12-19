package net.minecraft.nbt;

public record DoubleTag(double value) implements Tag {
    public static DoubleTag valueOf(double value) {
        return new DoubleTag(value);
    }
}
