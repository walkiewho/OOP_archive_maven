package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression;

public interface Compression {
    byte[] compress(byte[] data);

    byte[] decompress(byte[] data);
}
