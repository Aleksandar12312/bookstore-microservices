package com.projekat.cart_service.controller;

import com.projekat.cart_service.dto.CartItemDTO;
import com.projekat.cart_service.model.Cart;
import com.projekat.cart_service.model.Cartitem;
import com.projekat.cart_service.service.CartService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<List<Cart>> getAllCarts() {
        return new ResponseEntity<>(cartService.getAllCarts(),HttpStatus.OK);
    }
    @GetMapping("/user/{idUser}")
    public ResponseEntity<Cart> getCartByIdUser(@PathVariable Integer idUser) {
        return new ResponseEntity<>(cartService.getCartByIdUser(idUser),HttpStatus.OK);
    }
    @GetMapping("/user/{idUser}/items")
    public ResponseEntity<Set<Cartitem>> getCartItems(@PathVariable Integer idUser) {
        return new ResponseEntity<>(cartService.getCartItemsByUser(idUser),HttpStatus.OK);
    }

    @RateLimiter(name="createCartForUser",fallbackMethod = "createCartFallback")
    @PostMapping("/createCart/{idUser}")
    public ResponseEntity<Cart> createCartForUser(@PathVariable Integer idUser) {
        return new ResponseEntity<>(cartService.createCartForUser(idUser),HttpStatus.OK);
    }
    @RateLimiter(name="createCart",fallbackMethod = "createCartFallback")
    @PostMapping()
    public ResponseEntity<Cart> createCart(@RequestBody Cart cart) {
        Cart savedCart = cartService.createCart(cart);
        return ResponseEntity.status(201).body(savedCart);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCart(@PathVariable Integer id) {

        cartService.deleteCart(id);

        return ResponseEntity.noContent().build();
    }


//    @GetMapping("/{cartId}/items")
//    public ResponseEntity<Set<Cartitem>> getItems(@PathVariable Integer cartId) {
//
//       Set<Cartitem> items=cartService.getCartItems(cartId);
//
//        return new ResponseEntity<>(items, HttpStatus.OK);
//    }

    @PostMapping("/{cartId}/items/{bookId}")
    public ResponseEntity<Cart> addItem(@PathVariable Integer cartId,
                                        @PathVariable Integer bookId) {
        Cart cart = cartService.addItem(cartId, bookId);
        return ResponseEntity.status(201).body(cart);
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<Void> deleteItem(@PathVariable Integer itemId) {

        cartService.deleteItem(itemId);

        return ResponseEntity.noContent().build();
    }

    public ResponseEntity<Cart> filterDancersFallback(Exception exception) {
        return new ResponseEntity<>(HttpStatus.TOO_MANY_REQUESTS);
    }

}