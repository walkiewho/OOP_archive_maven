package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.filesystem;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileExtractor {
    private final Path outputDir;

    public FileExtractor(Path outputDir) {
        this.outputDir = outputDir;
    }

    public void extractFile(String relativePath, byte[] data) throws IOException {
        Path target = outputDir.resolve(relativePath);
        Files.createDirectories(target.getParent());
        Files.write(target, data);
    }
}