package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.repository.AccessRightRepository;
import com.example.demo.repository.FileRepository;
import com.example.demo.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AccessService {

    private final AccessRightRepository accessRightRepository;
    private final UserRepository userRepository;
    private final FileRepository fileRepository;

    public AccessService(AccessRightRepository accessRightRepository, UserRepository userRepository, FileRepository fileRepository) {
        this.accessRightRepository = accessRightRepository;
        this.userRepository = userRepository;
        this.fileRepository = fileRepository;
    }

  
    @Transactional
    public AccessRight grantAccess(Long fileId, String targetUsername, PermissionLevel permission) {
        
        File file = fileRepository.findById(fileId)
                .orElseThrow(() -> new EntityNotFoundException("File not found."));

        User targetUser = userRepository.findByUsername(targetUsername)
                .orElseThrow(() -> new EntityNotFoundException("Target user not found."));

        
        
        Optional<AccessRight> existingRight = accessRightRepository.findByFileAndUser(file, targetUser);

        AccessRight accessRight;
        
        if (existingRight.isPresent()) {
       
            accessRight = existingRight.get();
            accessRight.setPermission(permission);
        } else {
        
            accessRight = new AccessRight();
            accessRight.setFile(file);
            accessRight.setUser(targetUser);
            accessRight.setPermission(permission);
        }
        
        return accessRightRepository.save(accessRight);
    }
}