package com.telusko.springbootrest.repo;


import com.telusko.springbootrest.model.user;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userRepo extends JpaRepository<user,Integer> {
    user findByUsername(String username);
}
