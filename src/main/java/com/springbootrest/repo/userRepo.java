package com.springbootrest.repo;


import com.springbootrest.model.user;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userRepo extends JpaRepository<user,Integer> {
    user findByUsername(String username);
}
