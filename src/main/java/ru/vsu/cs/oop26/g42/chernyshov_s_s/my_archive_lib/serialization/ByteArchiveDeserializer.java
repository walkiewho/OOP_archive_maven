package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.serialization;

import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression.Compression;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.filesystem.FileExtractor;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ByteArchiveDeserializer extends ArchiveDeserializer {
    private final byte[] archiveData;

    public ByteArchiveDeserializer(byte[] archiveData) {
        this.archiveData = archiveData;
    }

    public void deserialize(Compression compression, FileExtractor extractor) throws IOException {
        try (InputStream in = new ByteArrayInputStream(archiveData)) {
            super.deserialize(in, compression, extractor);
        }
    }
}