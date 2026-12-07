package com.projekat.order_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "`order`", schema = "rzk_order")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idorder", nullable = false)
    private Integer id;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "orderAddress_idorderAddress", nullable = false)
    private Orderaddress orderaddress;


    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status;

    @Column(name="price")
    private Double price;

    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL)
    private Set<Orderitem> orderitems = new LinkedHashSet<>();


}