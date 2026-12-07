package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.serialization;

import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression.Compression;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.model.Archive;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class FileArchiveSerializer extends ArchiveSerializer {
    private final String outputPath;

    public FileArchiveSerializer(String outputPath) {
        this.outputPath = outputPath;
    }

    public void serialize(Archive archive, Compression compression) throws IOException {
        try (OutputStream out = new FileOutputStream(outputPath)) {
            super.serialize(archive, compression, out);
        }
    }
}
