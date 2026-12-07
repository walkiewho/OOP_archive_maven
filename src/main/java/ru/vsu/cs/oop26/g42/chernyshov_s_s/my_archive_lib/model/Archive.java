package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.model;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Archive {
    private final List<ArchiveEntry> entries = new ArrayList<>();

    public void addEntry(Path filePath) throws IOException {
        entries.add(new ArchiveEntry(filePath));
    }

    public void removeEntry(Path filePath) {
        Path abs = filePath.toAbsolutePath().normalize();
        entries.removeIf(e -> e.getFilePath().equals(abs));
    }

    public Optional<ArchiveEntry> findEntry(Path filePath) {
        return entries.stream().filter(e -> e.getFilePath().equals(filePath)).findFirst();
    }

    public List<ArchiveEntry> getEntries() {
        return List.copyOf(entries);
    }
}