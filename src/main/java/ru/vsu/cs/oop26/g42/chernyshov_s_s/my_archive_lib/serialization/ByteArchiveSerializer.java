package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.serialization;

import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression.Compression;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.model.Archive;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class ByteArchiveSerializer extends ArchiveSerializer {

    public byte[] serializeToBytes(Archive archive, Compression compression) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        super.serialize(archive, compression, bytes);
        return bytes.toByteArray();
    }
}