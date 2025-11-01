package com.shikhar.musicstreaming.entity;


import com.shikhar.musicstreaming.enums.Roles;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "players")
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(nullable = false, unique = true)
    private String username;

    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private Roles roles = Roles.USER;
}
