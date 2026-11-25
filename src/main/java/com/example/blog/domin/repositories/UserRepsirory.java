package com.example.blog.domin.repositories;

import com.example.blog.domin.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepsirory extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);

}
