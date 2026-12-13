package BT;

import java.util.Arrays;

public class Mang {
	public int timMax(int[] re) {
		//Tim so lon nhat trong mang
		int maxvalue=0;
		for(int i=1;i<re.length;i++) {
			if(maxvalue<re[i]) {
				maxvalue=re[i];
			}
		}
		return maxvalue ;
	}
	public static void main(String[] args) {
		int[]re = {1,2,3,4,5,6,7};
		Mang m = new Mang();
		System.out.println("Max value="+m.timMax(re));
	}
}
