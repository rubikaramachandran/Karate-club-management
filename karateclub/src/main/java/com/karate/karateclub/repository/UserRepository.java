
package com.karate.karateclub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.karate.karateclub.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
