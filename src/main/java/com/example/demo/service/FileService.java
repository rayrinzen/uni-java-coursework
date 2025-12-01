package com.example.demo.service;

import com.example.demo.model.File;
import com.example.demo.model.User;
import com.example.demo.model.PermissionLevel;
import com.example.demo.repository.AccessRightRepository;
import com.example.demo.repository.FileRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.util.SecurityContextUtils;
import jakarta.annotation.PostConstruct; // НОВИЙ ІМПОРТ
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;

@Service
public class FileService {


    @Value("${file.upload-dir:./uploads/}")
    private String uploadDir;

    private final FileRepository fileRepository;
    private final UserRepository userRepository;
    private final AccessRightRepository accessRightRepository; 

    public FileService(FileRepository fileRepository, UserRepository userRepository, AccessRightRepository accessRightRepository) {
        this.fileRepository = fileRepository;
        this.userRepository = userRepository;
        this.accessRightRepository = accessRightRepository;
 
    }
    

    @Transactional
    public void grantAccess(Long fileId, String targetUsername) {
 
        File file = fileRepository.findById(fileId)
                .orElseThrow(() -> new EntityNotFoundException("File not found with id: " + fileId));

 
        User user = userRepository.findByUsername(targetUsername)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + targetUsername));


        System.out.println(">>> УСПЕХ: Доступ к файлу " + fileId + " выдан пользователю " + targetUsername);

    }

   
    @PostConstruct
    public void init() {
         try {
           
            Files.createDirectories(Paths.get(uploadDir));
        } catch (IOException e) {
      
            throw new RuntimeException("Could not create upload directory!", e);
        }
    }

    @Transactional
    public File uploadFile(MultipartFile multipartFile) throws IOException {
        String username = SecurityContextUtils.getCurrentUsername();
        User owner = userRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("Owner not found"));

      
        String filename = String.format("%d_%s", System.currentTimeMillis(), multipartFile.getOriginalFilename());
        Path copyLocation = Paths.get(uploadDir + java.io.File.separator + filename);

     
        Files.copy(multipartFile.getInputStream(), copyLocation, StandardCopyOption.REPLACE_EXISTING);

       
        File file = new File();
        file.setFilename(multipartFile.getOriginalFilename());
        file.setStoragePath(filename); 
        file.setOwner(owner);
        file.setUploadDate(LocalDateTime.now());
        
        File savedFile = fileRepository.save(file);
        
        return savedFile;
    }


    @Transactional(readOnly = true)
    public Resource downloadFile(Long fileId) {
        File fileEntity = fileRepository.findById(fileId)
                .orElseThrow(() -> new EntityNotFoundException("File not found with id: " + fileId));
        
        try {
            Path filePath = Paths.get(uploadDir).resolve(fileEntity.getStoragePath()).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists() && resource.isReadable()) {
                return resource;
            } else {
                throw new RuntimeException("File not found or not readable.");
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException("Error reading file path.", e);
        }
    }


    @Transactional
    public void deleteFile(Long fileId) throws IOException {
        File file = fileRepository.findById(fileId)
                .orElseThrow(() -> new EntityNotFoundException("File not found with id: " + fileId));

        Path filePath = Paths.get(uploadDir).resolve(file.getStoragePath()).normalize();
        Files.deleteIfExists(filePath);

  
        fileRepository.delete(file);
    }
    
 
    
   
    @Transactional(readOnly = true)
    public boolean isOwner(Long fileId, String username) {
        return fileRepository.findById(fileId)
                .map(file -> file.getOwner().getUsername().equals(username))
                .orElse(false);
    }
    
   
    @Transactional(readOnly = true)
    public boolean hasReadAccess(Long fileId, String username) {
     
        if (isOwner(fileId, username)) {
            return true;
        }
        
        User user = userRepository.findByUsername(username).orElse(null);
        File file = fileRepository.findById(fileId).orElse(null);
        
        if (file == null || user == null) {
            return false;
        }
        
    
        boolean hasRead = accessRightRepository.existsByUserAndFileAndPermission(user, file, PermissionLevel.READ);
        boolean hasWrite = accessRightRepository.existsByUserAndFileAndPermission(user, file, PermissionLevel.WRITE);
        
        return hasRead || hasWrite;
    }
}