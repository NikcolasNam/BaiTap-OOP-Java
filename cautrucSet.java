package Lab9;

import java.util.HashSet;
import java.util.Set;

public class cautrucSet {

	public boolean containsDuplicate(int[] nums) {
		// 1. Khởi tạo một HashSet để lưu các phần tử đã duyệt qua.

		// Cấu trúc Set chỉ lưu giá trị duy nhất, giúp tra cứu nhanh với độ phức tạp
		// O(1).
		Set<Integer> seen = new HashSet<>();

		// 2. Duyệt qua từng số nguyên x trong mảng đầu vào nums
		for (int x : nums) {

			// 3. Thử thêm phần tử x vào tập hợp 'seen':
			// - Hàm add(x) trả về true nếu x chưa từng xuất hiện (và tự động thêm x vào
			// Set).
			// - Hàm add(x) trả về false nếu x đã tồn tại trong Set (phát hiện trùng lặp).
			// Dấu '!' dùng để đảo ngược điều kiện: nếu add(x) trả về false -> điều kiện if
			// đúng.
			if (!seen.add(x)) {
				// 4. Lập tức dừng vòng lặp và trả về true vì đã tìm thấy ít nhất một cặp trùng
				// lặp
				return true;
			}
		}
		// 5. Nếu chạy hết vòng lặp mà không kích hoạt điều kiện trên,
		// nghĩa là mọi phần tử trong mảng đều khác nhau -> trả về false.
		return false;

	}

	public static void main(String[] args) {

		cautrucSet c = new cautrucSet();

		// Khai báo các bộ test case

		int[] c1 = { 1, 2, 3, 4, 5 }; // Không trùng

		int[] c2 = { 1, 2, 3, 4, 4, 5 }; // Trùng liền kề

		int[] c3 = { 7, 2, 3, 4, 7 }; // Trùng ở hai đầu

		int[] c4 = { -1, 0, -2, -1 }; // Có số âm và số 0

		int[] c5 = { 10 }; // Chỉ có 1 phần tử

		int[] c6 = {}; // Mảng rỗng

		// In kết quả kiểm tra
		System.out.println("Case 1 (Không trùng): " + c.containsDuplicate(c1)+"\n"); // false

		System.out.println("Case 2 (Trùng liền kề): " + c.containsDuplicate(c2)+"\n"); // true

		System.out.println("Case 3 (Trùng 2 đầu): " + c.containsDuplicate(c3)+"\n"); // true

		System.out.println("Case 4 (Số âm): " + c.containsDuplicate(c4)+"\n"); // true

		System.out.println("Case 5 (1 phần tử): " + c.containsDuplicate(c5)+"\n"); // false

		System.out.println("Case 6 (Mảng rỗng): " + c.containsDuplicate(c6)+"n"); // false
	}
}
