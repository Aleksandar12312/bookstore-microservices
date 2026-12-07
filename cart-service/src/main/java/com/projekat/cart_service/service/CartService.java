package com.projekat.cart_service.service;

import com.projekat.cart_service.dto.CartItemDTO;
import com.projekat.cart_service.dto.InventoryBookDTO;
import com.projekat.cart_service.exception.UserAlredyHaveCart;
import com.projekat.cart_service.feign.InventoryProxy;
import com.projekat.cart_service.model.Cart;
import com.projekat.cart_service.model.Cartitem;
import com.projekat.cart_service.repository.CartItemRepository;
import com.projekat.cart_service.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final InventoryProxy inventoryProxy;

    public Cart createCart(Cart cart) {
        return cartRepository.save(cart);
    }
    public Cart createCartForUser(Integer idUser) {
        Optional<Cart> cartOptional = cartRepository.findByIdUser(idUser);
        if (cartOptional.isPresent()) {
            throw new UserAlredyHaveCart("User " + idUser + " already have a cart.");
        }
        else{
            Cart cart = new Cart();
            cart.setIdUser(idUser);
            cart.setStatus("ACTIVE");
            return cartRepository.save(cart);
        }
    }

    public void deleteCart(Integer id) {
        cartRepository.deleteById(id);
    }


    public Set<Cartitem> getCartItems(Integer cartId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow(
                () -> new RuntimeException("Cart not found"));
        return cart.getCartitems();
    }

    // ADD ITEM TO CART
    public Cart addItem(Integer cartId, Integer bookId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        InventoryBookDTO book = inventoryProxy.getBookById(bookId);

        handleCartItem(cart, book);

        return cartRepository.save(cart);
    }

    // DELETE ITEM
    public void deleteItem(Integer cartItemId) {

        cartItemRepository.deleteById(cartItemId);
    }

    private void handleCartItem(Cart cart, InventoryBookDTO book) {

        Cartitem existingItem = cart.getCartitems()
                .stream()
                .filter(i -> i.getIdBook().equals(book.getId()))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + 1);
        } else {
            Cartitem item = new Cartitem();
            item.setIdBook(book.getId());
            item.setPrice(book.getPrice());
            item.setQuantity(1);

            cart.addItem(item);
        }
    }

    public Set<Cartitem> getCartItemsByUser(Integer idUser) {

        Cart cart = cartRepository.findByIdUser(idUser)
                .orElseThrow(() -> new RuntimeException("Cart not found for user"));

        return cart.getCartitems();
    }

    public List<Cart> getAllCarts() {
        return  cartRepository.findAll();
    }

    public Cart getCartByIdUser(Integer idUser) {
        return cartRepository.findByIdUser(idUser).get();
    }


}
