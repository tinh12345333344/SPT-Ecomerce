package com.springboot.SPT.Ecomerce.respository;

import com.springboot.SPT.Ecomerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long > {

    Optional<User> findByEmail(String name);
}
