package BT;

import java.util.ArrayList;
import java.util.List;

// 1. Định nghĩa lớp Student mẫu để test
class Student {
	private String id;
	private String name;

	public Student(String id, String name) {
		this.id = id;
		this.name = name;
	}

	public String getId() {
		return id;
	}

	@Override
	public String toString() {
		return "Student{id='" + id + "', name='" + name + "'}";
	}
}

// 2. Lớp Remote chứa hàm xóa của bạn
public class remote {
	// Khởi tạo danh sách students để chứa dữ liệu
	private List<Student> students = new ArrayList<>();

	// Hàm thêm học sinh để phục vụ việc test
	public void addStudent(Student student) {
		students.add(student);
	}

	// Hàm hiển thị danh sách để kiểm tra kết quả
	public void printStudents() {
		System.out.println(students);
	}

	// Hàm xóa của bạn
	public boolean removeStudent(String id) {
		return students.removeIf(student->student.getId().equals(id));
	}

	// 3. Hàm main để chạy thử (Test)
	public static void main(String[] args) {
		remote remote = new remote();

		// Tạo các object Student mẫu và thêm vào danh sách
		remote.addStudent(new Student("SV01", "Nguyễn Văn A"));
		remote.addStudent(new Student("SV02", "Trần Thị B"));

		System.out.println("--- Danh sách ban đầu ---");
		remote.printStudents();

		// Gọi hàm xóa sinh viên có ID là "SV01"
		boolean isRemoved = remote.removeStudent("SV01");
		System.out.println("\nKết quả xóa (true/false): " + isRemoved);

		System.out.println("\n--- Danh sách sau khi xóa ---");
		remote.printStudents();
	}
}
