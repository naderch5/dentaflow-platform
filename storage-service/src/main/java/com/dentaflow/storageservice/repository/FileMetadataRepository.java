package com.dentaflow.storageservice.repository;

import com.dentaflow.storageservice.entity.FileMetadata;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface FileMetadataRepository extends JpaRepository<FileMetadata, UUID> {
    List<FileMetadata> findByEntityIdAndEntityType(UUID entityId, String entityType);
    List<FileMetadata> findByCategory(FileMetadata.FileCategory category);
    List<FileMetadata> findByUploadedBy(String uploadedBy);
}
