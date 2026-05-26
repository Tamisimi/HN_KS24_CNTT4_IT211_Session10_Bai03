package org.example.session10.service;

import lombok.extern.slf4j.Slf4j;
import org.example.session10.dto.CreateAccountDTO;
import org.example.session10.dto.CreateOrderDTO;
import org.example.session10.dto.PaymentRequestDTO;
import org.example.session10.entity.Order;
import org.example.session10.entity.User;
import org.example.session10.entity.UserAccount;
import org.example.session10.repository.OrderRepository;
import org.example.session10.repository.UserAccountRepository;
import org.example.session10.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class PaymentService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;
    private final OrderRepository orderRepository;

    public PaymentService(UserRepository userRepository,
                          UserAccountRepository accountRepository,
                          OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public UserAccount createAccount(CreateAccountDTO dto) {
        log.info("Bắt đầu tạo tài khoản cho userId: {}", dto.getUserId());

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy user với id: {}", dto.getUserId());
                    return new RuntimeException("Không tìm thấy người dùng");
                });

        UserAccount account = new UserAccount();
        account.setUser(user);
        account.setBalance(dto.getBalance());

        UserAccount saved = accountRepository.save(account);
        log.info("Tạo tài khoản thành công cho userId: {}", dto.getUserId());
        return saved;
    }

    @Transactional
    public Order createOrder(CreateOrderDTO dto) {
        log.info("Tạo đơn hàng cho userId: {}", dto.getUserId());

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(dto.getTotalAmount());
        order.setStatus("PENDING");

        Order saved = orderRepository.save(order);
        log.info("Tạo đơn hàng thành công - OrderId: {}", saved.getId());
        return saved;
    }

    @Transactional
    public String processPayment(PaymentRequestDTO dto) {
        log.info("Bắt đầu thanh toán - OrderId: {}, UserId: {}, Amount: {}",
                dto.getOrderId(), dto.getUserId(), dto.getAmount());

        // Giả lập lỗi hệ thống
        if (dto.getAmount() != null && dto.getAmount() == 9999) {
            log.error("LỖI HỆ THỐNG: Giả lập đứt kết nối database");
            throw new RuntimeException("Đứt kết nối DB");
        }

        Order order = orderRepository.findById(dto.getOrderId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy đơn hàng id: {}", dto.getOrderId());
                    return new RuntimeException("Không tìm thấy đơn hàng");
                });

        if (!order.getUser().getId().equals(dto.getUserId())) {
            log.warn("User {} không có quyền thanh toán order {}", dto.getUserId(), dto.getOrderId());
            throw new RuntimeException("Không có quyền thanh toán đơn hàng này");
        }

        if ("PAID".equals(order.getStatus())) {
            log.warn("Đơn hàng {} đã được thanh toán", dto.getOrderId());
            throw new RuntimeException("Đơn hàng đã được thanh toán");
        }

        UserAccount account = accountRepository.findByUserId(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy tài khoản"));

        if (account.getBalance() < dto.getAmount()) {
            log.warn("Số dư không đủ. Balance: {}, Amount: {}", account.getBalance(), dto.getAmount());
            throw new RuntimeException("Số dư không đủ");
        }

        // Thanh toán
        account.setBalance(account.getBalance() - dto.getAmount());
        order.setStatus("PAID");

        accountRepository.save(account);
        orderRepository.save(order);

        log.info("Thanh toán thành công - OrderId: {}", dto.getOrderId());
        return "Thanh toán thành công";
    }
}