package com.telusko.spring_boot_rest_JobApp.repo;

import com.telusko.spring_boot_rest_JobApp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {
    User findByUsername(String username);
}
