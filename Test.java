package Task1;

import java.time.LocalDate;
import java.util.Arrays;

public class Test {
public static void main(String[] args) {
	 // Hàm main để ní chạy test thử Task 1
        // Tạo dữ liệu mẫu: Khách hàng
        Customer c1 = new Customer(1, "Tèo", 1);
        Customer c2 = new Customer(2, "Tý", 2);

        // Tạo dữ liệu mẫu: Sản phẩm
        Product p1 = new Product("Coca", "Nuoc giai khat", 10);
        Product p2 = new Product("Pepsi" , "Nuoc giai khat" , 11);
        Product p3 = new Product( "Cá hộp 3 Cô Gái", "Đồ hộp", 25.0);

        // Tạo dữ liệu mẫu: Hóa đơn
     // 3. Tạo dữ liệu mẫu: Chi tiết hóa đơn (OrderItem gồm Product và số lượng mua)
        OrderItem item1 = new OrderItem(p1, 2); // Mua 2 lon Coca (2 * 10 = 20)
        OrderItem item2 = new OrderItem(p2, 3); // Mua 3 lon Pepsi (3 * 11 = 33)

        // 4. Tạo dữ liệu mẫu: Hóa đơn (Order)
        // Tham số gồm: (id, status, orderDate, deliveryDate, customer, danh sách items)
        Order o1 = new Order(101, "Đã giao", LocalDate.of(2026, 11, 15), LocalDate.of(2026, 11, 16), c1);

		Order o2 = new Order(102, "Đang giao", LocalDate.of(2026, 11, 17), LocalDate.of(2026, 11, 18), c2);

        // 5. Đưa toàn bộ hóa đơn vào lớp quản lý OrderManager
        System.out.println("========================================================");
        System.out.println("+++++++++++++++ TEST CÁC HÀM TRONG ORDER +++++++++++++++");
        System.out.println("Câu 1 (Nước giải khát giá > 10 trong o1): " + o1.getProducts("Nuoc giai khat", 10));
        System.out.println("Câu 3 (Nước giải khát rẻ nhất trong o1): " + o1.getCheapestProduct("Nuoc giai khat"));
        System.out.println("Câu 4 (Gom nhóm SP theo loại trong o1): " + o1.groupByCategory());
        System.out.println("Câu 5 (SP đắt nhất mỗi loại trong o1): " + o1.getMostExpensiveProductByCategory());

        System.out.println("\n========================================================");
        System.out.println("+++++++++++ TEST CÁC HÀM TRONG ORDER MANAGER +++++++++++");
        System.out.println("Câu 7 (SP khách Tier 1 mua từ 15/11 đến 18/11): ");
}
}