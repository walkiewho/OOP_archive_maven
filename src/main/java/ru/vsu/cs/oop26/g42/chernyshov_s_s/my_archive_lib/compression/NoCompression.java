package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression;

public class NoCompression implements Compression {
    @Override
    public byte[] compress(byte[] data) {
        return data;
    }

    @Override
    public byte[] decompress(byte[] data) {
        return data;
    }
}
