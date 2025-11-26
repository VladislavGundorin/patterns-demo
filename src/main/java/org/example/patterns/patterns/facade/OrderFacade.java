package org.example.patterns.patterns.facade;

import org.example.patterns.dto.OrderItemRequestDto;
import org.example.patterns.dto.OrderRequestDto;
import org.example.patterns.dto.OrderResponseDto;
import org.example.patterns.dto.OrderShortDto;
import org.example.patterns.model.*;
import org.example.patterns.patterns.Singleton.AppLogger;
import org.example.patterns.patterns.factory.PaymentService;
import org.example.patterns.patterns.factory.PaymentServiceFactory;
import org.example.patterns.service.BookService;
import org.example.patterns.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;


@Service
public class OrderFacade {

    private final BookService bookService;
    private final OrderService orderService;
    private final PaymentServiceFactory paymentServiceFactory = new PaymentServiceFactory();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public OrderFacade(BookService bookService, OrderService orderService) {
        this.bookService = bookService;
        this.orderService = orderService;
    }

    public OrderResponseDto createOrder(OrderRequestDto requestDto) {
        AppLogger.getInstance().log("Начало создания заказа");

        Order.OrderBuilder builder = new Order.OrderBuilder();
        long orderId = idGenerator.getAndIncrement();
        builder.id(orderId);

        for (OrderItemRequestDto itemDto : requestDto.getItems()) {
            Book book = bookService.getById(itemDto.getBookId());
            if (book == null) {
                throw new IllegalArgumentException("Книга с id=" + itemDto.getBookId() + " не найдена");
            }
            builder.addItem(new OrderItem(book, itemDto.getQuantity()));
        }

        Order order = builder.build();
        AppLogger.getInstance().log("Заказ #" + order.getId() + " сформирован. Сумма: " + order.getTotalPrice());

        PaymentType paymentType = PaymentType.valueOf(requestDto.getPaymentType().toUpperCase());
        PaymentService paymentService = paymentServiceFactory.createPaymentService(paymentType);

        paymentService.pay(order);

        OrderStatus newStatus = OrderStatus.PAID;
        order.setStatus(newStatus);

        AppLogger.getInstance().log("Заказ #" + order.getId() + " оплачен. Статус: " + newStatus);

        orderService.save(order);

        return new OrderResponseDto(order.getId(), order.getTotalPrice(), newStatus.name());
    }

    public OrderShortDto getOrderById(Long id) {
        Order order = orderService.getById(id);
        if (order == null) {
            return null;
        }
        return new OrderShortDto(order.getId(), order.getTotalPrice(), order.getStatus().name());
    }

    public List<OrderShortDto> getAllOrders() {
        return orderService.getAll().stream()
                .map(o -> new OrderShortDto(o.getId(), o.getTotalPrice(), o.getStatus().name()))
                .collect(Collectors.toList());
    }
}
