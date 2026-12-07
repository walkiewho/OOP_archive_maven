package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.filesystem;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileExtractor {
    public static void extractFile(Path outputDir, String relativePath, byte[] data) throws IOException {
        Path target = outputDir.resolve(relativePath);
        Files.createDirectories(target.getParent());
        Files.write(target, data);
    }
}