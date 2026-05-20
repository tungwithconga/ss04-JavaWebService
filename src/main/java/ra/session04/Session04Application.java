package ra.session04;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Session04Application {

    public static void main(String[] args) {
        SpringApplication.run(Session04Application.class, args);
    }
}
// Bai1:
// movies.toString() trả về chuỗi object mặc định.
// Class Movie không override toString().
// Spring Boot không thể convert sang JSON vì dữ liệu đã bị ép sang String.

// Bai2
// Đồng nghiệp B đúng.
//Vì:
//Ta đang tạo mới đơn hàng.
//orderId do server tự sinh.
//Client không biết trước ID.
//Hành động này không idempotent.
//Do đó phải dùng:
//POST /api/v1/orders