package Task1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OrderManager extends Order {
	private List<Order> order = new ArrayList<Order>();

	public OrderManager(long id, String status, LocalDate orderDate, LocalDate deliveryDate, Customer customer,
			List<Order> order) {
		super(id, status, orderDate, deliveryDate, customer);
		this.order = order;
	}

	public List<Order> getOrder() {
		return order;
	}

	public void setOrder(List<Order> order) {
		this.order = order;
	}

	// 6) Lấy tất cả hóa đơn có chứa ít nhất 1 sản phẩm thuộc category cho trước
	public List<Order> getAllOrdersBasedOnCategory(String category) {
		return order.stream() // Duyệt qua từng hóa đơn (Order)
				.filter(o -> o.getItems().stream() // Mở luồng con duyệt danh sách món hàng bên trong hóa đơn đó
						.anyMatch(item -> item.getP().getCategory().equalsIgnoreCase(category))) // .anyMatch() trả về
																									// true ngay nếu có
																									// ít nhất 1 món
																									// khớp category
				.collect(Collectors.toList()); // Gom các hóa đơn thỏa mãn thành List
	}

	// =========================================================================
	// 7) Lấy tất cả sản phẩm được đặt bởi khách hàng hạng tier trong khoảng thời
	// gian [from, to]
	public List<Product> getAllProductsOrderedByTierOn(int tier, LocalDate from, LocalDate to) {
		return order.stream() // Duyệt danh sách hóa đơn
				.filter(o -> o.getCustomer().getTier() == tier) // Lọc hóa đơn của khách hàng có hạng bằng tier
				.filter(o -> !o.getOrderDate().isBefore(from) && !o.getOrderDate().isAfter(to)) // Lọc ngày đặt không
																								// trước 'from' và không
																								// sau 'to' (tức là nằm
																								// trong đoạn [from,
																								// to])
				.flatMap(o -> o.getItems().stream()) // Dùng .flatMap() để "trải phẳng" nhiều danh sách OrderItem của
														// các hóa đơn thành 1 luồng Stream<OrderItem> duy nhất
				.map(OrderItem::getP) // Lấy đối tượng Product từ mỗi OrderItem
				.distinct() // Dùng .distinct() để xóa bớt các sản phẩm bị trùng lặp nếu khách mua nhiều lần
				.collect(Collectors.toList()); // Trả về List<Product>
	}

	// =========================================================================
	// 8) Lấy n hóa đơn gần đây nhất (ví dụ n = 3)
	public List<Order> get3RecentOrders(int n) {
		return order.stream() // Mở luồng duyệt hóa đơn
				.sorted(Comparator.comparing(Order::getOrderDate).reversed()) // Sắp xếp hóa đơn theo ngày đặt giảm dần
																				// (.reversed() để ngày mới nhất lên
																				// đầu)
				.limit(n) // Dùng .limit(n) để cắt lấy đúng n phần tử đầu tiên
				.collect(Collectors.toList()); // Gom thành List
	}

	// =========================================================================
	// 9) Lấy tất cả sản phẩm được đặt vào một ngày cụ thể
	public List<Product> getProductsByOrderedDate(LocalDate date) {
		return order.stream() // Duyệt hóa đơn
				.filter(o -> o.getOrderDate().equals(date)) // Lọc các hóa đơn có ngày đặt trùng với tham số date
				.flatMap(o -> o.getItems().stream()) // Trải phẳng các OrderItem của những hóa đơn tìm được
				.map(OrderItem::getP) // Chuyển sang Product
				.collect(Collectors.toList()); // Gom thành List
	}

	// =========================================================================
	// 10) Tính tổng tiền của tất cả hóa đơn trong một ngày cụ thể
	public double costOrderIn(LocalDate date) {
		return order.stream() // Duyệt hóa đơn
				.filter(o -> o.getOrderDate().equals(date)) // Lọc hóa đơn đúng ngày date
				.flatMap(o -> o.getItems().stream()) // Trải phẳng thành luồng các chi tiết hóa đơn
				.mapToDouble(item -> item.getP().getPrice() * item.getAmount()) // Chuyển sang luồng số thực
																				// (DoubleStream) tính tiền từng món =
																				// Giá * Số lượng
				.sum(); // Dùng .sum() cộng dồn toàn bộ lại
	}

	// =========================================================================
	// 11) Tính chi phí trung bình của các hóa đơn đặt trong một ngày cụ thể
	public double getAverageCostOrderOn(LocalDate date) {
		return order.stream() // Duyệt hóa đơn
				.filter(o -> o.getOrderDate().equals(date)) // Lọc hóa đơn theo ngày
				.mapToDouble(o -> o.getItems().stream() // Với mỗi hóa đơn, tính tổng tiền của riêng hóa đơn đó
						.mapToDouble(item -> item.getP().getPrice() * item.getAmount()).sum())
				.average() // Dùng .average() để tính trung bình cộng của các tổng tiền hóa đơn
				.orElse(0.0); // Nếu ngày đó không có đơn nào thì trả về 0.0
	}

	// =========================================================================
	// 12) Thống kê mã hóa đơn (id) và tổng số lượng sản phẩm trong hóa đơn đó
	public Map<Long, Integer> getStatisticOrders() {
		return order.stream() // Duyệt hóa đơn
				.collect(Collectors.toMap(Order::getId, // Key của Map là mã hóa đơn (Long)
						o -> o.getItems().stream().mapToInt(OrderItem::getAmount).sum() // Value là tổng số lượng
																						// (amount) của tất cả món trong
																						// đơn
				));
	}

	// =========================================================================
	// 13) Thống kê danh sách hóa đơn theo từng khách hàng
	public Map<Customer, List<Order>> getStatisticsOrderByCustomers() {
		return order.stream() // Duyệt hóa đơn
				.collect(Collectors.groupingBy(Order::getCustomer)); // Gom nhóm các Order có cùng đối tượng Customer
																		// vào chung 1 List
	}

	// =========================================================================
	// 14) Thống kê từng hóa đơn và tổng tiền của hóa đơn đó
	public Map<Order, Double> getStatisticOrderProducts() {
		return order.stream() // Duyệt hóa đơn
				.collect(Collectors.toMap(Function.identity(), // Key là chính đối tượng Order
						o -> o.getItems().stream() // Value là tổng tiền của hóa đơn đó
								.mapToDouble(item -> item.getP().getPrice() * item.getAmount()).sum()));
	}
}