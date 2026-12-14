package ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.filesystem;

import ru.vsu.cs.oop26.g42.chernyshov_s_s.my_archive_lib.model.Archive;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

public class FileCollector {
    public static Archive collect(List<String> paths) throws IOException {
        Archive archive = new Archive();
        for (String pathStr : paths) {
            Path path = Paths.get(pathStr).toAbsolutePath();
            if (Files.isDirectory(path)) {
                try (Stream<Path> stream = Files.walk(path)) {
                    stream.filter(Files::isRegularFile).forEach(p -> {
                        try {
                            archive.addEntry(p);
                        } catch (IOException e) {
                            throw new UncheckedIOException(e);
                        }
                    });
                }
            } else {
                archive.addEntry(path);
            }
        }
        return archive;
    }
}
