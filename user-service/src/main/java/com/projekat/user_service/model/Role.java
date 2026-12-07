package com.projekat.user_service.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "role", schema = "rzk_user")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idrole", nullable = false)
    private Integer id;

    @Size(max = 45)
    @Column(name = "role", length = 45)
    private String role;

//    @JsonIgnore
//    @OneToMany(mappedBy = "role")
//    private Set<User> users = new LinkedHashSet<>();


}