package Lab8;

import java.util.Arrays;

class Solution {
	public int[] getConcatenation(int[] num) {
		// Getconcatenation => Mảng nối
		// int[]num => Mảng ban đầu
		int n = num.length;// Độ dài mảng ban đầu
		int[] arr = new int[2 * n];
		if (n == 0 || num == null) {
			return new int[0];
			// Nếu mà độ dài mảng ban đầu bằng 0 or mảng ban đầu = null
			// Thì return ra 1 mảng mới là 0
		}
		for (int i = 0; i < n; i++) {
			arr[i] = num[i];
			arr[i + n] = num[i];

		}
		return arr;
	}
/////////////////////////////////////////////////////////////////////////
	public static void main(String[] args) {
		Solution s = new Solution();
		int[] num = new int[] { 1, 2, 3, 7, 8, 9 };
		int n = 3;
		int[] arr = s.getConcatenation(num);
		System.out.println("Độ dài mảng Nối" + "==" + "Getconcatenation" + " ");
		System.out.println("=======================");
		System.out.println("=>"+Arrays.toString(arr));
		// System.out.println("Độ dài mảng Random == Shuffle là " + " " + "=>" +
		// Arrays.toString(re));
	}
/////////////////////////////////////////////////////////////////////////////////	
}
class MangRandom{
	public int[] Shuffle(int n, int[]num) {
		//Shuffle ==> Mảng random
		int[] arr = new int[2*n];
		if( n == 0 || num == null) {
			return new int[0];
		}
		for(int i = 0 ; i < n ; i++) {
			arr[2*i] = num[i];//Chẵn thì nhân đôi tại index
			arr[2*i+1] = num[i+n];//Lẻ thì nhân đôi tại index và cộng thêm 1
		}
		return arr;
	}
	public static void main(String[] args) {
		MangRandom m = new MangRandom();
		int[] num = new int [] {1,2,3,6,7,8};
		int n = 3;
		int[] arr = m.Shuffle(n, num);
		System.out.println("Mảng Random" +"////"+"(Shuffle)"+"////");
		System.out.println("=>"+" "+ Arrays.toString(arr));
	}
}
