package Lab9;

import java.util.Arrays;
import java.util.Scanner;

public class Solution {
	public int[] getConCatenation(int[] num) {
		// getConcatenation == > Mảng nối

		int n = num.length;// N == Độ dài mảng num
		// arr == Là mảng mới tạo ra để gấp đôi đọ dài mảng cũ
		int[] arr = new int[2 * n];

		if (n == 0 || num == null || num.length == 0) {
			// Nếu độ dài mảng num ==0
			// Or Nếu mảng num rỗng/null/empty
			return new int[0];
			// +==> return ra mảng mới là 0
		}
		for (int i = 0; i < n; i++) {
			// Tạo vòng lặp bắt đầu tại vị trí thứ i là == 0
			// Đk dừng khi index(i) bằng hoặc lớn hơn độ dài mảng num
			arr[i] = num[i];
			// Mảng mới tạo ra ở nửa đầu mảng num
			// Sẽ bằng mảng num tại vị trí thứ i
			arr[i + n] = num[i];
			// Mảng mới tạo ra ở nửa sau mảng num
			// Sẽ bằng mảng num tại vị trí thứ i

		}
		return arr;// Nếu viết code đúng thì sẽ trả về mảng nối là arr
	}

	// Tạo 1 hàm main để test
	public static void main(String[] args) {
		// Tạo 1 constructor để khai báo biến
		Solution s = new Solution();
		// Dùng Scanner để nhập số lượng phần tử n mong muốn
		Scanner sc = new Scanner(System.in);
		// Nhập số lượng phần tử của mảng
		System.out.print("Nhập số lượng phần tử n của mảng num " + "=");
		// tạo 1 biến tên là n chấm nextInt(); để nhận dữ liệu đã nhập ở trên
		int n = sc.nextInt();

		// Khởi tạo mảng với kích thước n và nhập từng phần tử
		int[] num = new int[n];
		System.out.println("Nhập vào các phần tử của mảng" + "=");
		for (int i = 0; i < n; i++) {
			// Tạo vòng lặp bắt đầu tại vị trí thứ i là == 0
			// Đk dừng khi index(i) bằng hoặc lớn hơn độ dài mảng num
			System.out.print("Phần tử thứ " + i + "= ");
			// Mảng num tại index sẽ nhận dữ liệu dòng 41
			num[i] = sc.nextInt();
		}

		// Gọi hàm nối mảng và in kết quả
		int[] arr = s.getConCatenation(num);

		System.out.println("========================================================");
		System.out.println("+++++++++++++++ Chào ní +++++++++++++");
		System.out.println("Mảng ban đầu của ní là " + "=>" + Arrays.toString(num));
		System.out.println("Kết quả mảng nối của ní là " + "=> " + Arrays.toString(arr));

		sc.close(); // Đóng Scanner sau khi dùng xong
	}
}
