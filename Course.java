package Lab9;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import Lab5.Student; // Nhập lớp Student từ package Lab5

public class Course { // Bắt đầu khai báo lớp Khóa học (Course)
	private String id; // Mã khóa học
	private String title; // Tên khóa học
	private String type; // Loại khóa học (ví dụ: Lý thuyết, Thực hành)
	private List<Student> students; // Danh sách sinh viên đăng ký khóa học
	private String lecturer; // Tên giảng viên phụ trách

	public Course(String id, String title, String type, List<Student> students, String lecturer) {
		super();
		this.id = id;
		this.title = title;
		this.type = type;
		this.students = students;
		this.lecturer = lecturer;
	}

	public String getType() { // Hàm lấy giá trị thuộc tính type
		return type; // Trả về loại khóa học
	}

	public List<Student> getStudents() { // Hàm lấy danh sách sinh viên
		return students; // Trả về danh sách sinh viên của khóa học này
	}

	public String getLoai() { // Hàm lấy loại khóa học (tên tiếng Việt theo ý bạn)
		return type; // Trả về giá trị của biến type
	}
	

	@Override
	public String toString() {
		return "Course [id=" + id + ", title=" + title + ", type=" + type + ", students=" + students + ", lecturer="
				+ lecturer + "]";
	}
	public static void main(String[] args) {
		// 1. Tạo dữ liệu mẫu cho 3 sinh viên
		Student s1 = new Student("SV01", "Van A", "Nguyen", LocalDate.of(2004, 5, 15), 2022, 3.5);//Sv1
		
		Student s2 = new Student("SV02", "Thi B", "Tran", LocalDate.of(2005, 8, 20), 2023, 3.8);//Sv2
		
		Student s3 = new Student("SV03", "Van C", "Le", LocalDate.of(2004, 1, 10), 2022, 3.2);//Sv3

        // 2. Tạo 3 khóa học mẫu với số lượng sinh viên và loại khác nhau
        Course c1 = new Course("C01", "Cấu trúc dữ liệu", "Lý thuyết", Arrays.asList(s1, s2, s3), "Thầy Hùng"); // 3 SV nhưng là Lý thuyết (bị loại)
        Course c2 = new Course("C02", "Thực hành Java", "Thực hành", Arrays.asList(s1), "Cô Lan"); // 1 SV, Thực hành
        Course c3 = new Course("C03", "Thực hành Mạng", "Thực hành", Arrays.asList(s1, s2), "Thầy Nam"); // 2 SV, Thực hành (Đông nhất trong nhóm Thực hành)

        // 3. Tạo đối tượng Khoa và đưa 3 khóa học vào danh sách
        Faculty cntt = new Faculty("Công nghệ thông tin", "TP.HCM", Arrays.asList(c1, c2, c3));

        // 4. Gọi hàm và in kết quả ra màn hình Console
        Course ketQua = cntt.getMaxPracticalCourse(); // Gọi phương thức cần test
        System.out.println("Khóa học thực hành đông sinh viên nhất là: " + ketQua); // Kết quả phải in ra khóa C03 (2 SV)
    }}
	 class Faculty { // Bắt đầu khai báo lớp Khoa (Faculty) độc lập
		private String name; // Tên khoa
		private String address; // Địa chỉ khoa
		private List<Course> courses; // Danh sách các khóa học thuộc khoa này
		
		public Faculty(String name, String address, List<Course> courses) {
			super();
			this.name = name;
			this.address = address;
			this.courses = courses;
		}
		// Phương thức tìm khóa học thực hành có nhiều sinh viên nhất
		public Course getMaxPracticalCourse() {
			return courses.stream() // Biến danh sách courses thành luồng dữ liệu (Stream) để xử lý
					.filter(c -> c.getLoai().equals("Thực hành")) // Lọc giữ lại các khóa học có loại là "Thực hành"
					.max(Comparator.comparingInt(c -> c.getStudents().size())) // So sánh số lượng sinh viên (.size())
																				// để tìm khóa học đông nhất
					.orElse(null); // Trả về khóa học tìm được, hoặc trả về null nếu không có khóa thực hành nào
		}
}