package Lab9;

import java.util.Arrays;

public class toan { // Khai báo lớp đối tượng tên là "toan"

	// Hàm tìm tổng tài sản lớn nhất trong danh sách tài khoản của các khách hàng
	// Đầu vào: mảng 2 chiều (mỗi hàng là 1 khách hàng, mỗi cột là 1 ngân hàng)
	public int maximumWealth(int[][] accounts) {
		int best = 0;// Tạo biến lưu kỷ lục tài sản cao nhất (ban đầu gán bằng 0)
		for (int[] customer : accounts) {
			// Vòng lặp ngoài: Lấy ra từng mảng con (tức là từng khách hàng) trong bảng
			// accounts
			int wealth = 0;
			// Tạo biến tính tổng tiền của riêng khách hàng hiện tại
			// (reset về 0 mỗi khi sang người mới)
			for (int money : customer)
				// Vòng lặp trong: Lấy ra từng khoản tiền của khách hàng hiện tại
				wealth += money;
			// Cộng dồn từng khoản tiền vào tổng tài sản (wealth) của người đó
			best = Math.max(wealth, best);
			// So sánh tổng tiền của người vừa tính (wealth)
			// với kỷ lục cũ (best), số nào
			// lớn hơn thì giữ lại
		}
		return best;
		// Trả về con số tài sản lớn nhất sau khi đã duyệt hết tất cả khách hàng
	}

	public static void main(String[] args) {
		// Khởi tạo một đối tượng "t1" từ lớp "toan" để gọi được hàm bên trên
		toan t1 = new toan();
		// Tạo dữ liệu mẫu là một mảng 2 chiều gồm 3 khách hàng, mỗi người có 3 tài
		// khoản
		int[][] accounts = { { 1, 2, 3 }, // Khách hàng 1: Tổng =6
				{ 4, 5, 6 }, // Khách hàng 2: Tổng =15
				{ 7, 8, 9 }// Khách hàng 3: Tổng = 24
		};
		System.out.println("Data input="+"=>"+Arrays.deepToString(accounts));
		//Dùng deeptostring vì mảng 2 chiều
		// Gọi hàm maximumWealth, truyền mảng accounts vào
		// để tính và lưu đáp án vào biến ketqua
		int ketqua = t1.maximumWealth(accounts);
		// In kết quả cuối cùng ra màn hình console
		System.out.println("Khách hàng có gia trị max" + " " + "=>" + " " + ketqua);

	}
}
