package teccr.archiverservice.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class ArchiveService {
    @Value("${contentBasePath}")
    private String contentBasePath;

    public void archiveContent(String category, String id, String content) throws IOException {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        String timestamp = now.format(formatter);

        Path categoryDir = Paths.get(contentBasePath, category);
        Files.createDirectories(categoryDir);

        String filename = id + "_" + timestamp + ".txt";
        Path filePath = categoryDir.resolve(filename);
        Files.writeString(filePath, content);
    }
}