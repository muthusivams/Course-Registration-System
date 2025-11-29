package com.example.Course.Registration.System.repository;

import com.example.Course.Registration.System.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDetailsRepository extends JpaRepository<Users, Integer> {
    Users getByUsername(String username);
}
