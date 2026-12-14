package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression;

public enum CompressionType {
    NONE((byte) 0, new NoCompression()),
    RLE((byte) 1, new RleCompression()),
    LZW((byte) 2, new LzwCompression());

    private final byte id;
    private final Compression compression;

    CompressionType(byte id, Compression compression) {
        this.id = id;
        this.compression = compression;
    }

    public static CompressionType fromId(byte id) {
        for (CompressionType type : values()) {
            if (type.id == id) {
                return type;
            }
        }

        throw new IllegalArgumentException(
                "Неизвестный ID алгоритма сжатия: " + id
        );
    }

    public static CompressionType fromId(int id) {
        return fromId((byte) id);
    }

    public static CompressionType fromCompression(Compression compression) {
        for (CompressionType type : values()) {
            if (type.compression.getClass().equals(compression.getClass())) {
                return type;
            }
        }

        throw new IllegalArgumentException(
                "Неизвестный алгоритм сжатия"
        );
    }

    public byte getId() {
        return id;
    }

    public Compression getCompression() {
        return compression;
    }
}