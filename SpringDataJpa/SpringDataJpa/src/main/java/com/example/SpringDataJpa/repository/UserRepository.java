package com.example.SpringDataJpa.repository;

import com.example.SpringDataJpa.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<name of entity, primary key type>
public interface UserRepository extends JpaRepository<User, Long> {

    // for pagination
    @Override
    Page<User> findAll(Pageable pageable);
}
