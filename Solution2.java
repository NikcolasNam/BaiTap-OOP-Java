package Lab9;

public class Solution2 {
	public int findMaxConsecutiveOnes(int[] nums) {
		// findMaxConsecutiveones => tìm số lượng số 1 liên tiếp nhiều nhất
		// Tạo 1 biến tên n = độ dài của mảng nums
		int n = nums.length;
		// ĐK:Nếu n == 0 hoặc mảng nums bị rỗng/null/empty
		if (nums == null || n == 0) {
			// => trả về 1 mảng mới là 0
			return 0;
		}
		// Khai báo 2 biến để theo dõi
		int maxCount = 0; // Lưu số lượng số 1 liên tiếp nhiều nhất
		int currentCount = 0; // Đếm số lượng số 1 liên tiếp ở chuỗi hiện tạ
		// Duyệt qua từng phần tử trong mảng
		for (int i = 0; i < nums.length; i++) {
			// Vòng loop(Lặp) , tạo 1 index tại 0, index lớn hơn n thì dừng,index tăng dần
			if (nums[i] == 1) {
				// Nếu gặp số 1, tăng biến đếm hiện tại lên 1
				currentCount++;

				// Cập nhật kỷ lục mới nếu chuỗi hiện tại dài hơn kỷ lục cũ
				if (currentCount > maxCount) {
					maxCount = currentCount;
				}
			} else {
				// Nếu gặp số 0, chuỗi số 1 bị ngắt quãng -> reset biến đếm về 0
				currentCount = 0;
			}
		}

		// Sau khi duyệt hết mảng mới trả về kết quả cuối cùng
		return maxCount;
	}
	public static void main(String[] args) {
		//Tạo 1 hàm để khai báo biến
		Solution2 S = new Solution2();
		//Tạo 1 mảng tên nums để chứa phần tử
		int[] nums = {1, 1, 0, 1, 1, 1,1,1,1,1,11,1};
        
        // Gọi hàm và lưu kết quả trả về
        int currentCount = S.findMaxConsecutiveOnes(nums);
        
        // In kết quả ra màn hình (Kết quả sẽ là 3)
        System.out.println("So luong so 1 lien tiep nhieu nhat la: " + currentCount);
  
    }
}
