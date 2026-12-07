package com.projekat.user_service.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "address", schema = "rzk_user")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idaddress", nullable = false)
    private Integer id;

    @Size(max = 45)
    @NotNull
    @Column(name = "country", nullable = false, length = 45)
    private String country;

    @Size(max = 45)
    @NotNull
    @Column(name = "city", nullable = false, length = 45)
    private String city;

    @Size(max = 45)
    @NotNull
    @Column(name = "street", nullable = false, length = 45)
    private String street;

    @Size(min=3,max = 10)
    @NotNull
    @Column(name = "postalCode", nullable = false, length = 45)
    private String postalCode;

    @OneToOne(mappedBy = "address")
    @JsonBackReference
    private User users;


}