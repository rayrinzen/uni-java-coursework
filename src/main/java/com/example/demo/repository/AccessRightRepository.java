package com.example.demo.repository;

import com.example.demo.model.AccessRight;
import com.example.demo.model.File;
import com.example.demo.model.User;
import com.example.demo.model.PermissionLevel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccessRightRepository extends JpaRepository<AccessRight, Long> {
    

    Optional<AccessRight> findByFileAndUser(File file, User user);
    
    
    boolean existsByUserAndFileAndPermission(User user, File file, PermissionLevel permission);
}