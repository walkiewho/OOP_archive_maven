package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.serialization;

import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression.Compression;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.filesystem.FileExtractor;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class FileArchiveDeserializer extends ArchiveDeserializer {
    private final String archivePath;

    public FileArchiveDeserializer(String archivePath) {
        this.archivePath = archivePath;
    }

    public void deserialize(Compression compression, FileExtractor extractor) throws IOException {
        try (InputStream in = new FileInputStream(archivePath)) {
            super.deserialize(in, compression, extractor);
        }
    }
}