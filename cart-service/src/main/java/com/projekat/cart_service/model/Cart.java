package com.projekat.cart_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "cart", schema = "rzk_cart")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcart", nullable = false)
    private Integer id;

    @NotNull
    @Column(name = "idUser", nullable = false)
    private Integer idUser;

    @Size(max = 45)
    @Column(name = "status", length = 45)
    private String status;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    private Set<Cartitem> cartitems = new LinkedHashSet<>();
    public void addItem(Cartitem item) {

        cartitems.add(item);
        item.setCart(this);
    }

    public void removeItem(Cartitem item) {
        cartitems.remove(item);
        item.setCart(null);
    }

}