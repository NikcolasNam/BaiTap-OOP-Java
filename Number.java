package BT;

import java.util.Scanner;

public class Number {
	private int n;// tạo biến n chưa so luong phan tu

	private int value;// tạo biến value chứa gia trị phan tu

	public Number(int n, int value) {// Tạo constructor khai báo 2 biến trên
		this.n = n;
		this.value = value;
	}

	public int getValue() {// Tạo hàm get gọi lai giá trị value để xíu cần dùng
		return value;
	}

	public boolean checkOfnumber() {// boolean kiểm tra true/false

		if (value % 2 == 0) {// nếu giá trị chia hết cho 2

			return true;// đúng

		} else {// còn lại

			return false;// sai
		}
		
	}
	@Override
	public String toString() {
		return "Number [n=" + n + ", value=" + value + "]";
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);// Scanner nhập data vào

		System.out.println("Nhập sso lương ptu==");// nhìn lại dòng trên
		int x = sc.nextInt();// gọi biến x = sc.nextInt() để gán gtri

		if (x <= 0) // Khi x<0 thì
			throw new IllegalArgumentException("N>0");// Nhảy ra (throw new) là "N>0"
		System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
		try {
			for (int i = 0; i < x; i++) {// vòng loop bắt đầu tại i=0,và giá trị i lun bé hơn tổng luowgj phần từ nó
											// chứa là x
				System.out.println("Giá trị của n tại vị trí thứ i=" + i);
				System.out.println("---------------------------------------------------------------------");
				int v = sc.nextInt();// tạo bến tên v
				Number num = new Number(x, v);// tạo 1 construtor chứa x và v
				System.out.println("Mảng có x và v là ==" + num);
				if (num.checkOfnumber()) {// ktra coi chẵn or lẻ
					System.out.println("LÀ số chẵn =" + num.getValue());
				} else {
					System.out.println("LÀ số lẻ =" + num.getValue());
				}
			}
		} catch (IllegalArgumentException e) {
			System.out.println("Error=" + "N>0" + "Dell được n âm");
		} catch (Exception e) {
			System.out.println("Error=" + "N != String" + "I mean n luôn là double ạ");
		} finally {
			sc.close();
			System.out.println("=========================Programme đã save an toan r=============");
		}
	}
}
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Nhap so luong phan tu");
//		int n = sc.nextInt();
//		if (n <= 0) {
//			throw new IllegalArgumentException("N la so duong");
//		}
//		try {
//			for (int i = 0; i < n; i++) {
//				System.out.println("--" + "Gia tri tai vi tri thu i=" + i + "--");
//				int v = sc.nextInt();
//				Number num = new Number(v);
//				if (num.checkOfNumber()) {
//					System.out.println("===" + num.getValue() + "=" + "La so Chan" + "\t" + "===");
//					System.out.println("+++++++++++++++++++++++++++++++++++++");
//				} else {
//					System.out.println("======" + num.getValue() + "La so le" + "\t" + "======");
//					System.out.println("++++++++++++++++++++++++++++++++++++");
//				}
//			}
//		} catch (IllegalArgumentException e) {
//			System.out.println("Error=" + "N la so > 0");
//		} catch (Exception e) {
//			System.out.println("Error=" + "N la so != String");
//		} finally {
//			sc.close();
//			System.out.println("+++++++++++++++++" + "Programme da closed an toan" + "++++++++++++++");
//		}
//	}