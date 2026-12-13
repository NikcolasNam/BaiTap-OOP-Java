package Task3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

// Lớp Tác giả
class Author {
	private String name; // Tên tác giả
	private int birthYear; // Năm sinh

	public Author(String name, int birthYear) {
		this.name = name;
		this.birthYear = birthYear;
	}

	public String getName() {
		return name;
	}

	public int getBirthYear() {
		return birthYear;
	}
}

// Lớp Sách
class Book {
	private String id; // Mã sách
	private String title; // Tiêu đề sách
	private double price; // Giá tiền
	private String type; // Thể loại
	private int year; // Năm xuất bản
	private List<Author> authors; // Danh sách các tác giả viết cuốn sách này

	public Book(String id, String title, double price, String type, int year, List<Author> authors) {
		this.id = id;
		this.title = title;
		this.price = price;
		this.type = type;
		this.year = year;
		this.authors = authors;
	}

	public String getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public double getPrice() {
		return price;
	}

	public String getType() {
		return type;
	}

	public int getYear() {
		return year;
	}

	public List<Author> getAuthors() {
		return authors;
	}

	@Override
	public String toString() {
		return title + " (Năm: " + year + ")";
	}
}

// Lớp Thư viện
class Library {
	private String name; // Tên thư viện
	private List<Book> books; // Danh sách các quyển sách hiện có

	public Library(String name, List<Book> books) {
		this.name = name;
		this.books = books;
	}

	// =========================================================================
	// 1) Trả về quyển sách được xuất bản lâu nhất (tức là có năm xuất bản nhỏ nhất)
	public Book getOldestBook() {
		return books.stream() // Mở luồng duyệt danh sách sách
				.min(Comparator.comparingInt(Book::getYear)) // Dùng .min() so sánh năm xuất bản (int) để tìm năm nhỏ
																// nhất
				.orElse(null); // Nếu thư viện rỗng thì trả về null
	}

	// =========================================================================
	// 2) Thống kê các quyển sách theo năm (Key = năm xuất bản, Value = List<Book>)
	public Map<Integer, List<Book>> getBooksByYears() {
		return books.stream() // Mở luồng duyệt danh sách sách
				.collect(Collectors.groupingBy(Book::getYear)); // Gom nhóm các quyển sách có cùng năm xuất bản vào
																// chung 1 danh sách
	}

	// =========================================================================
	// 3) Tìm các quyển sách có năm xuất bản là 'year' và tên tác giả là
	// 'authorName'
	// Yêu cầu phụ: Các quyển sách phải được sắp xếp theo thứ tự bảng chữ cái của
	// tiêu đề
	public Set<Book> findBooks(String authorName, int year) {
		return books.stream() // Mở luồng duyệt danh sách sách
				.filter(b -> b.getYear() == year) // Điều kiện 1: Lọc sách có năm xuất bản bằng tham số year
				.filter(b -> b.getAuthors().stream() // Điều kiện 2: Mở luồng con kiểm tra danh sách tác giả của cuốn
														// sách đó
						.anyMatch(a -> a.getName().equalsIgnoreCase(authorName))) // Trả về true nếu có ít nhất 1 tác
																					// giả trùng tên authorName
				.collect(Collectors.toCollection(
						// Dùng TreeSet kèm Comparator theo tiêu đề để Set tự động sắp xếp theo bảng chữ
						// cái (A -> Z)
						() -> new TreeSet<>(Comparator.comparing(Book::getTitle))));
	}

	// Hàm main để ní test Task 3
	public static void main(String[] args) {
		Author a1 = new Author("Nguyễn Nhật Ánh", 1955);
		Author a2 = new Author("Nam Cao", 1915);

		Book b1 = new Book("B01", "Mắt Biếc", 85.0, "Truyện dài", 1990, Arrays.asList(a1));
		Book b2 = new Book("B02", "Cho Tôi Xin Một Vé Đi Tuổi Thơ", 75.0, "Truyện dài", 2008, Arrays.asList(a1));
		Book b3 = new Book("B03", "Chí Phèo", 50.0, "Truyện ngắn", 1941, Arrays.asList(a2));
		Book b4 = new Book("B04", "Cô Gái Đến Từ Hôm Qua", 80.0, "Truyện dài", 1990, Arrays.asList(a1));

		Library lib = new Library("Thư viện NLU", Arrays.asList(b1, b2, b3, b4));

		System.out.println("+++++++++++++++ Chào ní, kết quả Task 3 nè +++++++++++++");
		System.out.println("Câu 1 (Sách lâu đời nhất): " + lib.getOldestBook());
		System.out.println("Câu 2 (Thống kê sách theo năm): " + lib.getBooksByYears());
		System.out.println(
				"Câu 3 (Sách của Nguyễn Nhật Ánh năm 1990 xếp A-Z): " + lib.findBooks("Nguyễn Nhật Ánh", 1990));
	}
}
