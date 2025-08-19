package com.jeetu.airlineManagement.repository;

import com.jeetu.airlineManagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // find user by username (for login/authentication)
    Optional<User> findByUsername(String username);

    // check if username already exists
    boolean existsByUsername(String username);

    // custom query to fetch user role
    @Query("SELECT u.role FROM User u WHERE u.username = :username")
    String findRoleByUsername(String username);
}