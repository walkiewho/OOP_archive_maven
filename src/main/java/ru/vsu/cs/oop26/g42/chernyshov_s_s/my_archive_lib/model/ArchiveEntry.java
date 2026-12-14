package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.model;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ArchiveEntry {
    private final Path filePath;
    private final long checksum;

    public ArchiveEntry(Path filePath) throws IOException {
        if (!Files.exists(filePath) || !Files.isRegularFile(filePath)) {
            throw new FileNotFoundException("FileNotFound: " + filePath);
        }
        this.filePath = filePath.toAbsolutePath();
        this.checksum = Checksum.calcChecksum(this.filePath);
    }

    public Path getFilePath() {
        return filePath;
    }

    public long getChecksum() {
        return checksum;
    }
}