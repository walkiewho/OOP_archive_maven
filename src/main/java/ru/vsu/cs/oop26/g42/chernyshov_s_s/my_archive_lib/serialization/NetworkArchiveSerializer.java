package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.serialization;

import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression.Compression;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.model.Archive;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class NetworkArchiveSerializer extends ArchiveSerializer {
    private final String outputIP;

    public NetworkArchiveSerializer(String outputPath) {
        this.outputIP = outputPath;
    }

    public void serialize(Archive archive, Compression compression) throws IOException {
        // OutputStream out = new NetworkOutputStream(outputIP);
        // TODO можно добавить реализацию, но пока лень
        OutputStream out = OutputStream.nullOutputStream();
        super.serialize(archive, compression, out);
    }
}