package com.nurlansuleymanli.spring.repository;



import com.nurlansuleymanli.spring.entity.UserEntity;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUsername(String username);

    Optional<UserEntity> findByEmail(String email);

    @Modifying
    @Transactional
    @Query("""
        update UserEntity u
           set u.loginAttempts = u.loginAttempts + 1
         where u.username = :username
   """)
    void incrementLoginAttempts(@Param("username") String username);


    @Modifying
    @Transactional
    @Query("""
update UserEntity u
set u.locked=true
where u.username = :username
""")
    void lockedLoginAttempts(@Param("username") String username);


    @Modifying
    @Transactional
    @Query("""
        update UserEntity u
           set u.loginAttempts = 0,
               u.locked= false
         where u.username = :username
""")
    void updateLoginAttempts(@Param("username") String username);

    @Modifying
    @Transactional
    @Query("""
        update UserEntity u
           set u.loginAttempts = 0,
               u.locked= false
         where u.id = :id
""")
    void updateLoginAttempts(@Param("id") Long id);


}



