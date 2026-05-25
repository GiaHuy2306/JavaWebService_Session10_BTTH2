package com.btth2.service.impl;

import com.btth2.exception.BusinessException;
import com.btth2.exception.NotFoundException;
import com.btth2.model.dto.PaymentRequest;
import com.btth2.model.entity.Order;
import com.btth2.model.entity.User;
import com.btth2.model.entity.UserAccount;
import com.btth2.repository.OrderRepository;
import com.btth2.repository.UserAccountRepository;
import com.btth2.repository.UserRepository;
import com.btth2.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final UserRepository userRepository;
    private final UserAccountRepository userAccountRepository;
    private final OrderRepository orderRepository;


    @Override
    @Transactional
    public String pay(PaymentRequest request) {
        try {
            log.info("Bắt đầu thanh toán orderId={}, userId={}, amount={}",
                    request.getOrderId(), request.getUserId(), request.getAmount());

            User user = userRepository.findById(request.getUserId()).orElse(null);

            if (user == null){
                log.warn("Không tìm thấy user có id = {}", request.getUserId());
                throw new NotFoundException("Không tìm thấy User");
            }

            Order order = orderRepository.findById(request.getOrderId()).orElse(null);

            if (order == null){
                log.warn("Không tìm thấy order có id = {}", request.getOrderId());
                throw new NotFoundException("Không tìm thấy Order");
            }

            if (!order.getUser().getId().equals(user.getId())){
                log.warn("User {} không có quyền thanh toán order {}", user.getId(), order.getId());
                throw new BusinessException("User không có quyền thanh toán order này");
            }

            if ("PAID".equals(order.getStatus())){
                log.warn("Order {} đã được thanh toán rồi", order.getId());
                throw new BusinessException("Order đã thanh toán trước đó");
            }

            UserAccount userAccount = userAccountRepository.findByUserId(user.getId()).orElse(null);

            if (userAccount == null){
                log.warn("Không tìm thấy tài khoản user có id = {}", user.getId());
                throw new NotFoundException("Không tìm thấy tài khoản user");
            }

            if (userAccount.getBalance() < request.getAmount()){
                log.warn("Tài khoản user {} không đủ tiền để thanh toán order {}", user.getId(), order.getId());
                throw new BusinessException("Tài khoản user không đủ tiền để thanh toán order");
            }

            if (request.getAmount() == 9999) {

                throw new RuntimeException("Đứt kết nối DB");
            }

            userAccount.setBalance(
                    userAccount.getBalance() - request.getAmount()
            );

            order.setStatus("PAID");

            userAccountRepository.save(userAccount);

            orderRepository.save(order);

            log.info(
                    "Thanh toán thành công cho orderId={}",
                    order.getId()
            );

            return "Thanh toán thành công";

        } catch (Exception e) {
            log.error(
                    "Lỗi hệ thống khi thanh toán orderId={}",
                    request.getOrderId(),
                    e
            );

            throw e;
        }
    }
}
