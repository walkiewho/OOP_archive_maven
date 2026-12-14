package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.serialization;

import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression.Compression;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression.CompressionType;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.model.Archive;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.model.ArchiveEntry;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public abstract class ArchiveSerializer {
    private static final byte[] MAGIC = "MYAR".getBytes(StandardCharsets.UTF_8);
    private static final int VERSION = 2;


    public void serialize(Archive archive, Compression compression, OutputStream out) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(out))) {
            dos.write(MAGIC);
            dos.writeInt(VERSION);
            byte compressionID = CompressionType.fromCompression(compression).getId();
            dos.writeByte(compressionID);
            dos.writeInt(archive.getEntries().size());

            for (ArchiveEntry entry : archive.getEntries()) {
                String relativePath = entry.getFilePath().toString();
                byte[] pathBytes = relativePath.getBytes(StandardCharsets.UTF_8);
                byte[] rawData = Files.readAllBytes(entry.getFilePath());
                byte[] compressedData = compression.compress(rawData);

                dos.writeInt(pathBytes.length);
                dos.write(pathBytes);
                dos.writeLong(compressedData.length);
                dos.writeLong(entry.getChecksum());
                dos.write(compressedData);
            }
            dos.flush();
        }
    }
}
