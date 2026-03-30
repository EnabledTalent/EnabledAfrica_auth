package com.et.enabledafrica.repository;


import com.et.enabledafrica.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepository extends JpaRepository<User, String> {
  User findByUsername(String username);
}
