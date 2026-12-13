package Lab9; // Khai báo gói (package) chứa class này

import java.util.Arrays; // Import thư viện Arrays để hỗ trợ in mảng thành chuỗi

public class SolututionOnes {
	// Hàm tìm số lượng số 1 liên tiếp nhiều nhất trong mảng
	public int findMaxconsecutiveOnes(int[] num) {
		int n = num.length; // Lấy tổng số phần tử của mảng
		if (num == null || n == 0) { // Kiểm tra nếu mảng rỗng hoặc null
			return 0; // Trả về 0 vì không có phần tử nào
		}
		int currentcount = 0; // Biến đếm số lượng số 1 liên tiếp ở chuỗi hiện tại
		int maxcount = 0; // Biến lưu kỷ lục số lượng số 1 liên tiếp dài nhất
		
		for (int i = 0; i < n; i++) { // Duyệt qua từng phần tử từ đầu đến cuối mảng
			if (num[i] == 1) { // Nếu phần tử hiện tại là số 1
				currentcount++; // Tăng biến đếm chuỗi hiện tại lên 1
				
				if (currentcount > maxcount) { // Nếu chuỗi hiện tại dài hơn kỷ lục cũ
					maxcount = currentcount; // Cập nhật lại kỷ lục mới
				}
			} else { // Nếu gặp số khác 1 (chuỗi số 1 bị ngắt)
				currentcount = 0; // Đặt lại biến đếm hiện tại về 0 để đếm chuỗi mới
			}
		}
		return maxcount; // Trả về kết quả lớn nhất tìm được sau khi duyệt xong
	}

	public static void main(String[] args) {
		SolututionOnes s = new SolututionOnes(); // Tạo đối tượng để gọi hàm xử lý
		int[] num = {1, 1, 3, 4, 1, 1, 1, 1, 5, 1, 1, 1, 6}; // Khởi tạo mảng dữ liệu mẫu
		//Nếu có public "static" int findMaxconsecutiveOnes(int[] num) { 
		//=> có static thì gọi trục tiếp khỏi tạo 1 biến SolutionOnes s = new SolutionOnes();
		int n = 13; // Khai báo độ dài mảng (biến phụ, chưa dùng tới)
		int currentcount = 0; // Khai báo biến đếm (biến phụ, chưa dùng tới)
		int maxcount = s.findMaxconsecutiveOnes(num); // Gọi hàm tìm kết quả và lưu vào maxcount
		
		System.out.println("Tìm số lượng các số 1 đứng liên tiếp nhau nhiều nhất trong một mảng."); // In tiêu đề bài toán
		System.out.println("==> Mảng: " + Arrays.toString(num)); // In toàn bộ các phần tử của mảng
		System.out.println("==> Kết quả: " + maxcount); // In kết quả số lượng số 1 liên tiếp nhiều nhất
	}
	}
