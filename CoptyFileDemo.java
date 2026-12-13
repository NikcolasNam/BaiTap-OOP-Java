package Lab9;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CoptyFileDemo {
	public int[] twoSum(int[] nums, int target) {
		// Sổ tay lưu {giá_trị_số: vị_trí_index}
		Map<Integer, Integer> seen = new HashMap<>();

		// Duyệt lần lượt từng phần tử có trong mảng nums
		for (int i = 0; i < nums.length; i++) {
			// Tính số còn thiếu để cộng với nums[i] bằng target
			int complement = target - nums[i];

			// Nếu số còn thiếu đã xuất hiện ở các bước trước 
			//-> trả về [index_cũ, index_hiện_tại]
			if (seen.containsKey(complement)) {
				return new int[] { seen.get(complement), i };
			}

			// Chưa thấy thì ghi nhận số hiện tại và vị trí i 
			//vào sổ tay để các số sau tra cứu
			seen.put(nums[i], i);
		}

		// Trả về mảng rỗng nếu không có cặp nào thỏa mãn
		return new int[] {};
	}

	public static void main(String[] args) {
		CoptyFileDemo c = new CoptyFileDemo();
		int[] nums = { 2, 7, 6, 5, 3 };

		// Gọi hàm tìm 2 vị trí có tổng bằng 9
		int[] result = c.twoSum(nums, 9);

		// In mảng kết quả ra màn hình dưới dạng [index1, index2]
		System.out.println("Ket qua=" + Arrays.toString(result));
	}
}
