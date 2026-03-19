package com.example.Week1.service;

import com.example.Week1.notification.INotificationService;
import com.example.Week1.payment.IPaymentMethod;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    // Kiến thức: Khai báo interface (Abstraction) thay vì class cụ thể (Concretion).
    // Đây là cốt lõi của nguyên lý Dependency Inversion (DIP).
    private final IPaymentMethod paymentMethod;
    private final INotificationService notificationService;

    // Kiến thức: Constructor Injection - Cách tốt nhất để inject dependency hiện nay.
    // Dùng @Qualifier nếu không muốn lấy bean @Primary mặc định. Ở đây mình để Spring tự lấy bean mặc định.
    @Autowired
    public OrderService(IPaymentMethod paymentMethod, INotificationService notificationService) {
        this.paymentMethod = paymentMethod;
        this.notificationService = notificationService;
    }

    public void processOrder(String customer, String product, double amount) {
        System.out.println("Khách hàng: " + customer + " ,Sản phẩm: " + product);
        paymentMethod.pay(amount);
        String msg = "Đơn hàng " + product + " trị giá " + amount + " đã được xác nhận. Thanh toán qua: " + paymentMethod.getMethodName();
        notificationService.sendNotification(customer, msg);
    }
}