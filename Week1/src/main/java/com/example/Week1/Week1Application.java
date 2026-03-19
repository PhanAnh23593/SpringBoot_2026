package com.example.Week1;

import com.example.Week1.notification.impl.SmsNotification;
import com.example.Week1.payment.impl.BankTransferPayment;
import com.example.Week1.payment.impl.CashPayment;
import com.example.Week1.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Week1Application {

	public static void main(String[] args) {
		SpringApplication.run(Week1Application.class, args);
	}

	@Bean
	public CommandLineRunner run(ApplicationContext ctx, OrderService defaultOrderService) {
		return args -> {
			defaultOrderService.processOrder("Phan Thế Anh", "Dell", 10000000);
			// Demo bằng Manual DI: Đổi sang Chuyển khoản ngân hàng + SMS
			OrderService bankSmsService = new OrderService(
					ctx.getBean(BankTransferPayment.class),
					ctx.getBean(SmsNotification.class)
			);
			bankSmsService.processOrder("CTHV", "Iphone 20 Pro Max", 300000000);
			OrderService cashEmailService = new OrderService(
					ctx.getBean(CashPayment.class),
					ctx.getBean("emailNotification", com.example.Week1.notification.impl.EmailNotification.class) // Lấy bằng tên bean
			);
			cashEmailService.processOrder("CTHV", "HOA", 2000);
		};
	}
}