package Lab9;

import java.util.Arrays;
import java.util.Iterator;

public class Error {
		public int[] findErrorNums(int[] nums) {
			
			//Tạo 1 mảng nums,findErrorNums là method(phuong thuc) de tim ra so bi lỗi trong mảng nums
			
			int n = nums.length;// biến n là độ dài của mảng nums
			
			int[]count = new int[n+1];//mảng count là 1 mảng mới mở rộng và chứa biến kết quả sau
			
			if( nums == null || n == 0 ) {
				
				//Nếu mảng nums == rỗng/null/empty, và biến n == 0
				
				return new int [0];
				
				//Thì return mảng 0
			}
			for (int num : nums) {//Duyệt các số num nằm trong mảng nums
				
				count[num]++;//count tăng dần theo số num
				}
			int dulicate = -1;//Lưu biến trùng
			
			int missing = -1;//Lưu biến thiếu
			
			for(int i = 1 ; i <= n ; i++ ) {
				//Duyệt index tại i = 1,đến hết n và tại n ,i tăng dần
				
				if(count[i] == 2) {// nếu count tại vị trí i == 2/trùng
					dulicate = i;//biến trùng tại i
					
				}else if(count[i] == 0){//trường hợp còn lại count tại vị trí i == 0/không có
					
					missing = i;//biến thiếu tại vị trí i
				}
			}
				return new int[] {dulicate,missing};//chạy hết thì trả về mảng mới chứa dulicate và missing
				//Chứa mảng trùng và thiếu 
			}
		public static void main(String[] args) {
			Error e = new Error();
			int[]nums = {1,2,2,3,4,6};
			int[]count = e.findErrorNums(nums);
			System.out.println("Kết quả=" + Arrays.toString(count));
			System.out.println("Dulicate(Trùng)="+count[0]);
			System.out.println("Missing(Thiếu)="+count[1]);
		}
		}
