package com.dentaflow.storageservice.service;

import com.dentaflow.storageservice.dto.FileResponse;
import com.dentaflow.storageservice.entity.FileMetadata;
import com.dentaflow.storageservice.repository.FileMetadataRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class StorageService {

    private final FileMetadataRepository fileMetadataRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public FileResponse uploadFile(MultipartFile file, FileMetadata.FileCategory category,
                                   UUID entityId, String entityType, String uploadedBy) {
        try {
            // Create upload directory if not exists
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Generate unique filename
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String uniqueFilename = UUID.randomUUID().toString() + extension;

            // Save file to disk
            Path filePath = uploadPath.resolve(uniqueFilename);
            Files.copy(file.getInputStream(), filePath);

            // Save metadata to database
            FileMetadata metadata = FileMetadata.builder()
                    .fileName(uniqueFilename)
                    .originalName(originalFilename)
                    .filePath(filePath.toString())
                    .fileType(file.getContentType())
                    .fileSize(file.getSize())
                    .category(category)
                    .entityId(entityId)
                    .entityType(entityType)
                    .uploadedBy(uploadedBy)
                    .build();

            FileMetadata saved = fileMetadataRepository.save(metadata);
            log.info("File uploaded: {}", uniqueFilename);

            return FileResponse.fromEntity(saved);

        } catch (IOException e) {
            log.error("File upload failed: {}", e.getMessage());
            throw new RuntimeException("Failed to upload file: " + e.getMessage());
        }
    }

    public Resource downloadFile(UUID fileId) {
        try {
            FileMetadata metadata = fileMetadataRepository.findById(fileId)
                    .orElseThrow(() -> new RuntimeException("File not found"));

            Path filePath = Paths.get(metadata.getFilePath());
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists() && resource.isReadable()) {
                return resource;
            } else {
                throw new RuntimeException("File not found or not readable");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error downloading file: " + e.getMessage());
        }
    }

    public List<FileResponse> getFilesByEntity(UUID entityId, String entityType) {
        return fileMetadataRepository.findByEntityIdAndEntityType(entityId, entityType)
                .stream()
                .map(FileResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public void deleteFile(UUID fileId) {
        FileMetadata metadata = fileMetadataRepository.findById(fileId)
                .orElseThrow(() -> new RuntimeException("File not found"));

        try {
            Files.deleteIfExists(Paths.get(metadata.getFilePath()));
            fileMetadataRepository.delete(metadata);
            log.info("File deleted: {}", metadata.getFileName());
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete file: " + e.getMessage());
        }
    }
}
