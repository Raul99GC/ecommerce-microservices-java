package com.app.rcg.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.rcg.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
