package com.projekat.order_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "orderaddress", schema = "rzk_order")
public class Orderaddress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idorderAddress", nullable = false)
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

    @Size(max = 45)
    @NotNull
    @Column(name = "postalCode", nullable = false, length = 45)
    private String postalCode;


}