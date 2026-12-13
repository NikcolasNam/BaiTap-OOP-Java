package Task1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Order {
//id => mã hoá đơn
	private long id;
//	trạng thái (status),
	private String status;
//	ngày lập hóa đơn (orderDate)
	private LocalDate orderDate;
//	ngày giao => LocalDate deliveryDate
	protected LocalDate deliveryDate;
//	khách hàng (customer),
	protected Customer customer;
//	 Danh sách các món hàng trong hóa đơn
	protected List<OrderItem> items = new ArrayList<>();

	public Order(long id, String status, LocalDate orderDate, LocalDate deliveryDate, Customer customer) {
		this.id = id;
		this.status = status;
		this.orderDate = orderDate;
		this.deliveryDate = deliveryDate;
		this.customer = customer;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public long getId() {
		return id;
	}

	public LocalDate getOrderDate() {
		return orderDate;
	}

	public LocalDate getDeliveryDate() {
		return deliveryDate;
	}

	public Customer getCustomer() {
		return customer;
	}

	public List<OrderItem> getItems() {
		return items;
	}

	public void addItem(Product p, int amount) {
		if (p == null || amount <= 0) return;
	}
	public boolean SameCategory(String category){
		return items.stream().map(oi->oi.getP()).anyMatch(p->p.samecategory(category));
}
	//Note:
	//1. items.stream()
//	• Mở một luồng dữ liệu (stream) từ danh sách items (các mục hàng OrderItem trong đơn hàng/giỏ hàng).
//2. .map(oi -> oi.getP())
//	• Chuyển đổi từng phần tử. Thay vì cầm cả cục OrderItem (gồm cả số lượng và sản phẩm), bước này chỉ lấy ra đúng đối tượng Product (p) bên trong nó.
//3. .filter(p -> p.samecategory(category) && p.isHigherPrice(threshold))
//	• Đây là bộ lọc giữ lại những sản phẩm thỏa mãn đồng thời 2 điều kiện (nhờ dấu &&):
//		• p.samecategory(category): Sản phẩm phải cùng danh mục với category truyền vào (ví dụ: "Điện thoại").
//		• p.isHigherPrice(threshold): Giá của sản phẩm phải cao hơn ngưỡng threshold (ví dụ: lớn hơn 10.000.000).
//4. .toList()
//	• Gom tất cả các sản phẩm vượt qua được bước lọc ở trên lại thành một danh sách List<Product> hoàn chỉnh để trả về.
	public List<Product> getProducts(String category, double threshold) {
		//1. Lấy ra sp(sp,giới hạn)
		return items.stream().map(oi -> oi.getP()).filter(p -> p.samecategory(category) && p.isHigherPrice(threshold))
				.toList();
	}
	public List<Product>getProductsByCategoryAndDecreasingPrice(String category, double percent) {
		//2.Lấy danh sách các sản phẩm thuộc danh mục (category) cho trước 
		// * và thực hiện giảm giá các sản phẩm này theo tỷ lệ phần trăm (percent).
		return items.stream().map(oi-> oi.getP()).filter(p->p.samecategory(category)).map(p->p.decreasePrice(percent)).toList();
	}
	// 3) Tìm sản phẩm rẻ nhất thuộc category cho trước
    public Product getCheapestProduct(String category) {
        return items.stream() // Mở luồng duyệt items
                .map(OrderItem::getP) // Lấy Product ra
                .filter(p -> p.getCategory().equalsIgnoreCase(category)) // Lọc theo category cho trước
                .min(Comparator.comparingDouble(Product::getPrice)) // Dùng .min() kết hợp Comparator để so sánh giá (double) và tìm ra sản phẩm rẻ nhất
                .orElse(null); // Vì .min() trả về Optional (có thể rỗng), nên dùng .orElse(null) để nếu không tìm thấy thì trả về null cho an toàn
    }
 // 4) Thống kê sản phẩm theo category (Key = tên loại, Value = Danh sách sản phẩm)
    public Map<String, List<Product>> groupByCategory() {
        return items.stream() // Mở luồng duyệt items
                .map(OrderItem::getP) // Lấy Product ra
                .collect(Collectors.groupingBy(Product::getCategory)); // Dùng Collectors.groupingBy() để tự động gom các sản phẩm có cùng category vào chung một List
    }
 // 5) Tìm sản phẩm đắt nhất theo từng category
    public Map<String, Product> getMostExpensiveProductByCategory() {
        return items.stream() // Mở luồng duyệt items
                .map(OrderItem::getP) // Lấy Product ra
                .collect(Collectors.toMap(
                        Product::getCategory, // Tham số 1: Key của Map là tên category
                        Function.identity(), // Tham số 2: Value của Map là chính đối tượng Product đó
                        BinaryOperator.maxBy(Comparator.comparingDouble(Product::getPrice)) // Tham số 3: Nếu gặp 2 sản phẩm trùng Key (cùng category), giữ lại sản phẩm có giá cao hơn
                ));
    }
	
}