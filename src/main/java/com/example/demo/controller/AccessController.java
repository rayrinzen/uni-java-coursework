package com.example.demo.controller;

import com.example.demo.dto.AccessRequest;
import com.example.demo.model.AccessRight;
import com.example.demo.service.AccessService;
import com.example.demo.service.FileService;
import com.example.demo.util.SecurityContextUtils;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/access")
public class AccessController {

    private final AccessService accessService;
    private final FileService fileService; 

    public AccessController(AccessService accessService, FileService fileService) {
        this.accessService = accessService;
        this.fileService = fileService;
    }

    @PostMapping("/{fileId}")

    @PreAuthorize("@fileService.isOwner(#fileId, authentication.name) or hasRole('ADMIN')")
    public ResponseEntity<String> grantAccess(
            @PathVariable Long fileId,
            @RequestBody AccessRequest request) {

        String ownerUsername = SecurityContextUtils.getCurrentUsername();
        
        if (request.getTargetUsername().equals(ownerUsername)) {
            return new ResponseEntity<>("Cannot grant access to self. Access is inherent.", HttpStatus.BAD_REQUEST);
        }

        try {
            AccessRight granted = accessService.grantAccess(
                    fileId,
                    request.getTargetUsername(),
                    request.getPermission()
            );
            
    
            String response = String.format("Access '%s' granted by %s to user %s for File ID %d.", 
                                            granted.getPermission(), ownerUsername, granted.getUser().getUsername(), fileId);
            return new ResponseEntity<>(response, HttpStatus.OK);
            
        } catch (EntityNotFoundException e) {
    
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed to grant access.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}