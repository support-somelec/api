package com.missionmanager.System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.missionmanager.System.entity.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
 Optional<User> findByRole(String role);
 
 Optional<User> findByDc(String dc);
    
    Optional<User> findByRoleAndUr(String role,String ur);
}
