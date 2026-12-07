package com.projekat.order_service.service;

import com.projekat.order_service.dto.AddressDTO;
import com.projekat.order_service.dto.CartItemDTO;
import com.projekat.order_service.exception.WrongStatusException;
import com.projekat.order_service.feign.CartProxy;
import com.projekat.order_service.feign.UserProxy;
import com.projekat.order_service.model.*;
import com.projekat.order_service.repository.OrderAddressRepository;
import com.projekat.order_service.repository.OrderItemRepository;
import com.projekat.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final UserProxy userProxy;
    private final CartProxy cartProxy;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderAddressRepository orderAddressRepository;


    public Order createOrder(Integer userId) {

        AddressDTO addressDTO = getUserAddress(userId);
        Set<CartItemDTO> cartItems = getCartItems(userId);

        Orderaddress orderAddress = createOrderAddress(addressDTO);

        Order order = new Order();
        order.setOrderaddress(orderAddress);
        order.setStatus(Status.PENDING);

        Set<Orderitem> orderItems = createOrderItems(cartItems, order);
        order.setOrderitems(orderItems);

        double totalAmount = 0.0;

        for (Orderitem item : orderItems) {
            totalAmount += item.getPrice() * item.getQuantity();
        }

        order.setPrice(totalAmount);

        return orderRepository.save(order);
    }

    // GET ORDER BY ID
    public Order getOrderById(Integer id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // GET ALL ORDERS
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // UPDATE ORDER
    public Order updateOrder(Integer id, Order updatedOrder) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        boolean valid = false;
        for (Status s : Status.values()) {
            if (s == updatedOrder.getStatus()) {
                valid = true;
                break;
            }
        }

        if (!valid) {
            throw new WrongStatusException("Status does not belong to enum");
        }
        order.setStatus(updatedOrder.getStatus());
        order.setPrice(updatedOrder.getPrice());

        return orderRepository.save(order);
    }

    // DELETE ORDER
    public void deleteOrder(Integer id) {

        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found");
        }

        orderRepository.deleteById(id);
    }

    // UPDATE STATUS (posebna operacija)
    public Order updateStatus(Integer id, Status status) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);

        return orderRepository.save(order);
    }


    ///
    /// PRIVATNE METODE!!!
    /// ///

    private AddressDTO getUserAddress(Integer userId) {
        return userProxy.getAddressByUserId(userId);
    }

    private Set<CartItemDTO> getCartItems(Integer userId) {
        return cartProxy.getCartItems(userId);
    }

    private Orderaddress createOrderAddress(AddressDTO addressDTO) {

        Orderaddress orderAddress = new Orderaddress();

        orderAddress.setCity(addressDTO.getCity());
        orderAddress.setStreet(addressDTO.getStreet());
        orderAddress.setCountry(addressDTO.getCountry());
        orderAddress.setPostalCode(addressDTO.getPostalCode());

        return orderAddressRepository.save(orderAddress);
    }

    private Order createOrderEntity(Orderaddress orderAddress) {

        Order order = new Order();
        double totalAmount = 0.0;

        for (Orderitem item : order.getOrderitems()) {
            totalAmount += item.getPrice() * item.getQuantity();
            System.out.println("------------------------------");
            System.out.println(item.getQuantity()*item.getPrice());
        }

        order.setPrice(totalAmount);
        order.setOrderaddress(orderAddress);
        order.setStatus(Status.PENDING);

        return orderRepository.save(order);
    }

    private Set<Orderitem> createOrderItems(Set<CartItemDTO> cartItems, Order order) {

        Set<Orderitem> orderItems = new HashSet<>();

        for (CartItemDTO cartItem : cartItems) {

            Orderitem item = new Orderitem();

            item.setIdBook(cartItem.getIdBook());
            item.setPrice(cartItem.getPrice());
            item.setQuantity(cartItem.getQuantity());

            item.setOrder(order);

            orderItems.add(item);
        }

        return orderItems;
    }


}
