package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.serialization;

import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression.Compression;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression.CompressionType;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.filesystem.FileExtractor;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.model.Checksum;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public abstract class ArchiveDeserializer {
    private static final byte[] MAGIC = "MYAR".getBytes(StandardCharsets.UTF_8);
    private static final int CURRENT_VERSION = 2;


    public void deserialize(InputStream in, FileExtractor extractor) throws IOException {
        try (DataInputStream dis = new DataInputStream(new BufferedInputStream(in))) {

            byte[] magic = new byte[4];
            dis.readFully(magic);
            if (!Arrays.equals(magic, MAGIC)) {
                throw new IOException("неверный формат архива");
            }

            int version = dis.readInt();
            if (version != CURRENT_VERSION) {
                throw new IOException("неподдерживаемая версия архива. ожидается: " + CURRENT_VERSION + ", получено: " + version);
            }

            byte compressionID = dis.readByte();
            Compression compression = CompressionType.fromId(compressionID).getCompression();

            int fileCount = dis.readInt();

            for (int i = 0; i < fileCount; i++) {
                int pathLen = dis.readInt();
                byte[] pathBytes = new byte[pathLen];
                dis.readFully(pathBytes);
                String relativePath = new String(pathBytes, StandardCharsets.UTF_8);

                long compressedSize = dis.readLong();
                long expectedChecksum = dis.readLong();

                byte[] compressedData = new byte[(int) compressedSize];
                dis.readFully(compressedData);

                byte[] rawData = compression.decompress(compressedData);

                long actualChecksum = Checksum.calcChecksum(rawData);
                if (actualChecksum != expectedChecksum) {
                    throw new IOException(String.format("Ошибка целостности данных: чексумма не совпадает для файла '%s'. Ожидалось: %d, получено: %d", relativePath, expectedChecksum, actualChecksum));
                }

                extractor.extractFile(relativePath, rawData);
            }
        }
    }
}

