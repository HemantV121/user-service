package com.cts.adoptionanalyzer.userapp.repository;

import com.cts.adoptionanalyzer.userapp.model.UserEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity,Long> {
    
    Optional<UserEntity> findByUsername(String username);

    @Modifying
    @Transactional
    @Query("UPDATE UserEntity u SET u.password = :password WHERE u.id = :id AND u.username = :username")
    int updatePassword(@Param("id") Long id, @Param("username") String name,@Param("password") String password);

}
