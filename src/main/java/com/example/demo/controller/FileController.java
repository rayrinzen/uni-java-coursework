package com.example.demo.controller;

import com.example.demo.model.File;
import com.example.demo.service.FileService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


@RestController
@RequestMapping("/api/files")
public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }


    @PostMapping("/upload")
    @PreAuthorize("isAuthenticated()") 
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please select a file to upload.");
        }
        try {
            File savedFile = fileService.uploadFile(file);
 
            return new ResponseEntity<>("File uploaded successfully. ID: " + savedFile.getId() + ", Owner: " + savedFile.getOwner().getUsername(), HttpStatus.CREATED);
        } catch (IOException e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("File upload failed due to I/O error.");
        } catch (RuntimeException e) {

             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }


    @GetMapping("/{fileId}")
    @PreAuthorize("@fileService.hasReadAccess(#fileId, authentication.name) or hasRole('ADMIN')")
    public ResponseEntity<Resource> downloadFile(@PathVariable Long fileId) {
        try {
            Resource resource = fileService.downloadFile(fileId);
            
    
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);

        } catch (EntityNotFoundException e) {
      
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); 
        } catch (Exception e) {
         
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); 
        }
    }


    @DeleteMapping("/{fileId}")
  
    @PreAuthorize("@fileService.isOwner(#fileId, authentication.name) or hasRole('ADMIN')")
    public ResponseEntity<String> deleteFile(@PathVariable Long fileId) {
        try {
            fileService.deleteFile(fileId);
            return ResponseEntity.ok("File deleted successfully.");
        } catch (EntityNotFoundException e) {
  
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("File not found.");
        } catch (IOException e) {
        
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Could not delete file from storage.");
        }
    }

    @PostMapping("/{fileId}/grant")
    @PreAuthorize("@fileService.isOwner(#fileId, authentication.name) or hasRole('ADMIN')")
    public ResponseEntity<String> grantAccess(@PathVariable Long fileId, @RequestBody java.util.Map<String, String> request) {
        String targetUsername = request.get("username");
        
        if (targetUsername == null || targetUsername.isEmpty()) {
            return ResponseEntity.badRequest().body("Username is required");
        }

        try {
            fileService.grantAccess(fileId, targetUsername);
            return ResponseEntity.ok("Access granted to user: " + targetUsername);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}