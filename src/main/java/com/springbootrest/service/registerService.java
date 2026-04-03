package com.springbootrest.service;


import com.springbootrest.model.user;
import com.springbootrest.repo.userRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class registerService {
    @Autowired
    private userRepo repo;
    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(BCryptPasswordEncoder.BCryptVersion.$2A,12);

    public user addUser(user user) {
        user.setPassword(encoder.encode(user.getPassword()));
        System.out.println(encoder.encode(user.getPassword()));
        return repo.save(user);
    }


}
