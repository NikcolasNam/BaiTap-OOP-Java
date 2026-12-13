package BT;

import java.util.Arrays;
import java.util.Scanner;

public class CTDL {
	int n, value;

	public CTDL(int value) {
		this.value = value;
	}

	public int getValue() {
		return value;
	}

	public boolean checkOfNumber() {

		if (value % 2 == 0) {

			return true;
			
		} else {
			
			return false;
		}
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Nhập số lương phần tư n=");
		
		int n = sc.nextInt();

		if (n <= 0) {
			throw new IllegalArgumentException("N > 0");
		}
		try {
			for (int i = 0; i < n; i++) {

				System.out.println("Gia tri tai vi tri thu i=" + i);

				int v = sc.nextInt();

				CTDL c = new CTDL(v);

				if (c.checkOfNumber()) {

					System.out.println(c.getValue() + "=>" + "Là số chẵn");
				}

				else {
					System.out.println(c.getValue() + "=>" + "Là số lẻ");
				}
			}
		} catch (IllegalArgumentException e) {

			System.out.println("Error=" + "N>0" + e.getMessage());
			
		} catch (Exception e) {
			
			System.out.println("Error=" + "N!= String");
			
		} finally {
			
			sc.close();
			
			System.out.println("Programme đã save an toàn");
		}
	}
}