package com.tja.bank.repository;

import com.tja.bank.entiy.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    Boolean existsByEmail(String email);

    Boolean existsByAccountNumber(String email);

    User findByAccountNumber(String email);

    User findByFirstName(String firstName);

    Boolean existsByFirstName(String firstName);


}
