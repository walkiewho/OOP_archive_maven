package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.model;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class Checksum {
    private static final long FNV_OFFSET_BASIS = 0xcbf29ce484222325L;
    private static final long FNV_PRIME = 0x100000001b3L;

    public static long calcChecksum(byte[] data) {
        long hash = FNV_OFFSET_BASIS;
        for (byte b : data) {
            hash ^= (b & 0xff);
            hash *= FNV_PRIME;
        }
        return hash;
    }

    public static long calcChecksum(Path filePath) throws IOException {
        long hash = FNV_OFFSET_BASIS;
        byte[] buffer = new byte[8192];
        try (InputStream in = new BufferedInputStream(Files.newInputStream(filePath))) {
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                for (int i = 0; i < bytesRead; i++) {
                    hash ^= (buffer[i] & 0xff);
                    hash *= FNV_PRIME;
                }
            }
        }
        return hash;
    }
}