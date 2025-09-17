package com.ecommerce.project.service;

import com.ecommerce.project.payload.OrderDTO;
import jakarta.transaction.Transactional;

public interface OrderService {
    @Transactional
    OrderDTO placeOrder(String emailId, String paymentMethod, Long addressId, String pgName, String pgStatus, String pgPaymentId, String pgResponseMessage);
}
