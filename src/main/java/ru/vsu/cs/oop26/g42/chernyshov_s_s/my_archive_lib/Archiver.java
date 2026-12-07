package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib;

import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.compression.Compression;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.filesystem.FileExtractor;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.serialization.ByteArchiveDeserializer;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.serialization.ByteArchiveSerializer;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.serialization.FileArchiveDeserializer;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.serialization.FileArchiveSerializer;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.model.Archive;
import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.filesystem.FileCollector;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

public class Archiver {
    public void createArchiveToFile(List<String> inputPaths, String outputPath, Compression compression) throws IOException {
        Archive archive = buildArchive(inputPaths);
        FileArchiveSerializer serializer = new FileArchiveSerializer(outputPath);
        serializer.serialize(archive, compression);
    }

    public byte[] createArchiveToBytes(List<String> inputPaths, Compression compression) throws IOException {
        Archive archive = buildArchive(inputPaths);
        ByteArchiveSerializer serializer = new ByteArchiveSerializer();
        return serializer.serializeToBytes(archive, compression);
    }

    private Archive buildArchive(List<String> inputPaths) throws IOException {
        FileCollector collector = new FileCollector();
        return collector.collect(inputPaths);
    }

    public void extractArchiveFromFile(String archivePath, String outputDir, Compression compression) throws IOException {
        FileArchiveDeserializer deserializer = new FileArchiveDeserializer(archivePath);
        FileExtractor extractor = new FileExtractor(Paths.get(outputDir));

        deserializer.deserialize(compression, extractor);
    }

    public void extractArchiveFromBytes(byte[] archiveData, String outputDir, Compression compression) throws IOException {
        ByteArchiveDeserializer deserializer = new ByteArchiveDeserializer(archiveData);
        FileExtractor extractor = new FileExtractor(Paths.get(outputDir));

        deserializer.deserialize(compression, extractor);
    }
}