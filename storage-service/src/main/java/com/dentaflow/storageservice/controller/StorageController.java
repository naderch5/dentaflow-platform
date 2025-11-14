package com.dentaflow.storageservice.controller;

import com.dentaflow.storageservice.dto.FileResponse;
import com.dentaflow.storageservice.entity.FileMetadata;
import com.dentaflow.storageservice.service.StorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/storage")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class StorageController {

    private final StorageService storageService;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("category") FileMetadata.FileCategory category,
            @RequestParam(value = "entityId", required = false) UUID entityId,
            @RequestParam(value = "entityType", required = false) String entityType,
            @RequestParam(value = "uploadedBy", required = false) String uploadedBy) {
        try {
            FileResponse response = storageService.uploadFile(file, category, entityId, entityType, uploadedBy);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/download/{fileId}")
    public ResponseEntity<Resource> downloadFile(@PathVariable UUID fileId) {
        try {
            Resource resource = storageService.downloadFile(fileId);
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/entity/{entityId}")
    public ResponseEntity<List<FileResponse>> getFilesByEntity(
            @PathVariable UUID entityId,
            @RequestParam String entityType) {
        return ResponseEntity.ok(storageService.getFilesByEntity(entityId, entityType));
    }

    @DeleteMapping("/{fileId}")
    public ResponseEntity<?> deleteFile(@PathVariable UUID fileId) {
        try {
            storageService.deleteFile(fileId);
            return ResponseEntity.ok(Map.of("message", "File deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Storage Service is running!");
    }
}
