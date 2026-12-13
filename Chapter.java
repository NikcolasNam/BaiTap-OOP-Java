package Task2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Chapter {


	// Lớp Chương sách (dùng cho Sách tham khảo)
	    private String title; // Tiêu đề chương
	    private int numPages; // Số trang của chương

	    public Chapter(String title, int numPages) {
	        this.title = title;
	        this.numPages = numPages;
	    }

	    public String getTitle() { return title; }
	    public int getNumPages() { return numPages; }
	}

	// 1) Lớp cha trừu tượng Ấn phẩm (chứa các thuộc tính chung)
	abstract class Publication {
	    protected String title; // Tiêu đề ấn phẩm
	    protected int numPages; // Tổng số trang
	    protected int pubYear; // Năm xuất bản
	    protected String author; // Tên tác giả
	    protected double price; // Giá bán

	    // 2) Constructor khởi tạo cho lớp cha
	    public Publication(String title, int numPages, int pubYear, String author, double price) {
	        this.title = title;
	        this.numPages = numPages;
	        this.pubYear = pubYear;
	        this.author = author;
	        this.price = price;
	    }

	    public String getTitle() { return title; }
	    public int getPubYear() { return pubYear; }
	    public String getAuthor() { return author; }
	    public double getPrice() { return price; }

	    // 3) Phương thức trừu tượng để lớp con tự định nghĩa loại ấn phẩm của mình
	    public abstract String getType();

	    // 4) Kiểm tra ấn phẩm có phải tạp chí và xuất bản cách đây 10 năm không
	    public boolean isMagazine10YearsAgo() {
	        int currentYear = LocalDate.now().getYear(); // Lấy năm hiện tại của hệ thống (ví dụ 2026)
	        // Dùng instanceof để kiểm tra có phải là Tạp chí không, VÀ lấy năm hiện tại trừ năm xuất bản xem có bằng 10 không
	        return (this instanceof Magazine) && (currentYear - this.pubYear == 10);
	    }

	    // 5) Kiểm tra hai ấn phẩm có cùng loại và cùng tác giả hay không
	    public boolean isSameTypeAndAuthor(Publication other) {
	        if (other == null) return false; // Nếu đối tượng truyền vào bị null thì trả về false luôn cho khỏi lỗi
	        // Dùng .getClass() để so sánh 2 đối tượng có cùng thuộc 1 class (cùng loại) hay không, kết hợp so sánh tên tác giả
	        return this.getClass().equals(other.getClass()) && this.author.equalsIgnoreCase(other.author);
	    }

	    @Override
	    public String toString() {
	        return "[" + getType() + "] " + title + " (" + pubYear + ") - " + price + "k";
	    }
	}

	// Lớp Tạp chí kế thừa lớp Ấn phẩm
	class Magazine extends Publication {
	    private String magazineName; // Tên tạp chí

	    public Magazine(String title, int numPages, int pubYear, String author, double price, String magazineName) {
	        super(title, numPages, pubYear, author, price); // Gọi constructor của lớp cha Publication
	        this.magazineName = magazineName;
	    }

	    public String getMagazineName() { return magazineName; }

	    @Override
	    public String getType() {
	        return "Tạp chí"; // Trả về tên loại là Tạp chí
	    }
	}

	// Lớp Sách tham khảo kế thừa lớp Ấn phẩm
	class ReferenceBook extends Publication {
	    private String field; // Lĩnh vực (Y học, Giáo dục...)
	    private List<Chapter> chapters; // Danh sách các chương sách

	    public ReferenceBook(String title, int numPages, int pubYear, String author, double price, String field, List<Chapter> chapters) {
	        super(title, numPages, pubYear, author, price); // Gọi constructor lớp cha
	        this.field = field;
	        this.chapters = chapters;
	    }

	    public List<Chapter> getChapters() { return chapters; }

	    @Override
	    public String getType() {
	        return "Sách tham khảo"; // Trả về tên loại là Sách tham khảo
	    }

	    // Hàm phụ trợ: Tìm số trang của chương dài nhất trong cuốn sách này
	    public int getMaxChapterPages() {
	        return chapters.stream() // Duyệt danh sách chương
	                .mapToInt(Chapter::getNumPages) // Chuyển sang luồng số nguyên (số trang từng chương)
	                .max() // Tìm số lớn nhất
	                .orElse(0); // Nếu sách chưa có chương nào thì trả về 0
	    }
	}

	// Lớp Nhà sách quản lý danh sách tất cả ấn phẩm
	class Bookstore {
	    private List<Publication> publications;

	     Bookstore(List<Publication> publications) {
	        this.publications = publications;
	    }

	    // =========================================================================
	    // 6) Tính tổng tiền của tất cả ấn phẩm trong nhà sách
	    public double getTotalPrice() {
	        return publications.stream() // Mở luồng duyệt danh sách ấn phẩm
	                .mapToDouble(Publication::getPrice) // Lấy giá tiền (double) của từng ấn phẩm
	                .sum(); // Cộng tổng toàn bộ lại
	    }

	    // =========================================================================
	    // 7) Tìm quyển sách tham khảo có chương sách nhiều trang nhất
	    public ReferenceBook findRefBookWithLongestChapter() {
	        return publications.stream() // Duyệt danh sách ấn phẩm
	                .filter(p -> p instanceof ReferenceBook) // Chỉ giữ lại những cuốn là Sách tham khảo
	                .map(p -> (ReferenceBook) p) // Ép kiểu từ Publication xuống ReferenceBook để gọi được hàm getMaxChapterPages()
	                .max(Comparator.comparingInt(ReferenceBook::getMaxChapterPages)) // So sánh xem cuốn nào có chương nhiều trang nhất
	                .orElse(null); // Nếu không có sách tham khảo nào thì trả về null
	    }

	    // =========================================================================
	    // 8) Tìm xem trong danh sách có chứa tạp chí có tên cho trước hay không
	    public boolean containsMagazine(String magName) {
	        return publications.stream() // Duyệt danh sách ấn phẩm
	                .filter(p -> p instanceof Magazine) // Lọc ra các ấn phẩm là Tạp chí
	                .map(p -> (Magazine) p) // Ép kiểu về Magazine để lấy tên tạp chí
	                .anyMatch(m -> m.getMagazineName().equalsIgnoreCase(magName)); // Trả về true nếu có ít nhất 1 tạp chí trùng tên
	    }

	    // =========================================================================
	    // 9) Lấy ra danh sách các tạp chí được xuất bản vào 1 năm cho trước
	    public List<Magazine> getMagazinesByYear(int year) {
	        return publications.stream() // Duyệt danh sách ấn phẩm
	                .filter(p -> p instanceof Magazine && p.getPubYear() == year) // Lọc vừa là Tạp chí vừa đúng năm xuất bản
	                .map(p -> (Magazine) p) // Ép kiểu về Magazine
	                .collect(Collectors.toList()); // Gom thành List<Magazine>
	    }

	    // =========================================================================
	    // 10) Sắp xếp ấn phẩm tăng dần theo tiêu đề và giảm dần theo năm xuất bản
	    public void sortPublications() {
	        publications.sort(
	                Comparator.comparing(Publication::getTitle) // Tiêu chí 1: Sắp xếp tăng dần theo tiêu đề (A -> Z)
	                        .thenComparing(Comparator.comparingInt(Publication::getPubYear).reversed()) // Tiêu chí 2: Nếu trùng tiêu đề thì sắp giảm dần theo năm xuất bản
	        );
	    }

	    // =========================================================================
	    // 11) Thống kê số lượng ấn phẩm theo năm xuất bản (Ví dụ: 2020: 5, 2021: 10)
	    public Map<Integer, Long> countPublicationsByYear() {
	        return publications.stream() // Duyệt danh sách ấn phẩm
	                .collect(Collectors.groupingBy(
	                        Publication::getPubYear, // Key là năm xuất bản
	                        Collectors.counting() // Value là đếm số lượng phần tử rơi vào năm đó (kiểu Long)
	                ));
	    }

	    // Hàm main để ní test Task 2
	    public static void main(String[] args) {
	        Magazine m1 = new Magazine("Số đặc biệt mùa thu", 50, 2016, "Nguyễn Văn A", 30.0, "Hoa Học Trò");
	        Magazine m2 = new Magazine("Công nghệ AI 2026", 60, 2026, "Trần Thị B", 45.0, "Thế Giới Vi Tính");

	        ReferenceBook r1 = new ReferenceBook("Cấu trúc dữ liệu", 300, 2022, "Nguyễn Văn A", 120.0, "CNTT",
	                Arrays.asList(new Chapter("Chương 1: Mảng", 40), new Chapter("Chương 2: Cây nhị phân", 95)));

	        List<Publication> list = new ArrayList<>(Arrays.asList(m1, m2, r1));
	        Bookstore store = new Bookstore(list);

	        System.out.println("+++++++++++++++ Chào ní, kết quả Task 2 nè +++++++++++++");
	        System.out.println("Câu 4 (m1 xuất bản cách đây 10 năm?): " + m1.isMagazine10YearsAgo());
	        System.out.println("Câu 6 (Tổng tiền nhà sách): " + store.getTotalPrice() + "k");
	        System.out.println("Câu 7 (Sách có chương dài nhất): " + store.findRefBookWithLongestChapter());
	        System.out.println("Câu 8 (Có tạp chí Hoa Học Trò không?): " + store.containsMagazine("Hoa Học Trò"));
	        System.out.println("Câu 11 (Thống kê theo năm): " + store.countPublicationsByYear());
	    }
}
