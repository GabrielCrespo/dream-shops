package com.dailycodework.dreamshops.service;

import com.dailycodework.dreamshops.dto.OrderResponse;
import com.dailycodework.dreamshops.enums.OrderStatus;
import com.dailycodework.dreamshops.exception.ResourceNotFoundException;
import com.dailycodework.dreamshops.model.Cart;
import com.dailycodework.dreamshops.model.Order;
import com.dailycodework.dreamshops.model.OrderItem;
import com.dailycodework.dreamshops.model.Product;
import com.dailycodework.dreamshops.repository.OrderRepository;
import com.dailycodework.dreamshops.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    private final ProductRepository productRepository;

    private final CartService cartService;

    private final ModelMapper mapper;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository, CartService cartService, ModelMapper mapper) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.cartService = cartService;
        this.mapper = mapper;
    }

    public OrderResponse place(Long userId) {

        Cart cart = cartService.getById(userId);
        Order order = createOrder(cart);

        order.setOrderItems(createOrderItems(order, cart));
        order.setTotalAmount(order.calculateTotalAmount());

        order = orderRepository.save(order);

        cartService.clear(cart.getId());

        return mapper.map(order, OrderResponse.class);
    }

    public OrderResponse getById(Long id) {
        return orderRepository.findById(id).map(order -> mapper.map(order, OrderResponse.class))
                .orElseThrow(() -> new ResourceNotFoundException("Order not found!!"));
    }

    private Order createOrder(Cart cart) {
        Order order = new Order();
        order.setUser(cart.getUser());
        order.setOrderStatus(OrderStatus.PENDING);
        order.setDate(LocalDate.now());

        return order;
    }

    private Set<OrderItem> createOrderItems(Order order, Cart cart) {

        return cart.getCartItems().stream()
                .map(cartItem -> {

                    Product product = cartItem.getProduct();
                    product.setInventory(product.getInventory() - cartItem.getQuantity());
                    productRepository.save(product);

                    return new OrderItem(
                            order,
                            product,
                            cartItem.getQuantity(),
                            cartItem.getUnitPrice()
                    );
                }).collect(Collectors.toSet());
    }
}
