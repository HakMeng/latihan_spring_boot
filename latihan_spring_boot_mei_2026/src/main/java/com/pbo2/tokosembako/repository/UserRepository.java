package com.pbo2.tokosembako.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pbo2.tokosembako.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsernameAndPassword(String username, String password);
}