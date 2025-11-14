package com.dentaflow.storageservice.dto;

import com.dentaflow.storageservice.entity.FileMetadata;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FileResponse {
    private UUID fileId;
    private String fileName;
    private String originalName;
    private String fileType;
    private Long fileSize;
    private FileMetadata.FileCategory category;
    private UUID entityId;
    private String entityType;
    private String uploadedBy;
    private LocalDateTime uploadedAt;
    private String downloadUrl;

    public static FileResponse fromEntity(FileMetadata file) {
        return FileResponse.builder()
                .fileId(file.getFileId())
                .fileName(file.getFileName())
                .originalName(file.getOriginalName())
                .fileType(file.getFileType())
                .fileSize(file.getFileSize())
                .category(file.getCategory())
                .entityId(file.getEntityId())
                .entityType(file.getEntityType())
                .uploadedBy(file.getUploadedBy())
                .uploadedAt(file.getUploadedAt())
                .downloadUrl("/api/storage/download/" + file.getFileId())
                .build();
    }
}
