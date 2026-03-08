package com.nurlansuleymanli.spring.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.*;

import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;


import java.time.LocalDateTime;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users", schema = "public")
public class UserEntity {


    public UserEntity(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(unique = true)
    @Size(min = 3, max = 20)
    String username;

    @Column(unique = true)
    @Email
    String email;

    @Size(min = 6)
    String password;

    boolean active = true;
    boolean locked = false;
    int loginAttempts = 0;

    @CreationTimestamp
    LocalDateTime createdAt;
}
