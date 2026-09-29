package com.saurabh.SmartPay_BackEnd.repositories.user;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.saurabh.SmartPay_BackEnd.domain.entities.auth.Role;
import com.saurabh.SmartPay_BackEnd.domain.entities.user.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
	@Query("SELECT u FROM User u WHERE u.email = :email LIMIT 1")
    Optional<User> findByEmail(@Param("email") String email);

@Query("SELECT u FROM User u WHERE u.role = :role")
    List<User> findByRole(@Param("role") Role role);
}
