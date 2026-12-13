package BT;

import java.util.Arrays;
import java.util.Random;

public class Array2D {
	// So luong ptu trong mang =n
	int n;
	// int[][]matrixA,matrixB = goi ten 2 mang
	int[][] matrixA;
	int[][] matrixB;

	public Array2D(int n) {
		if (n <= 0) {
			throw new IllegalArgumentException("N la luon lon hon 0");
		}
		this.n = n;
		this.matrixA = new int[n][n];
		this.matrixB = new int[n][n];
		generateValue();
	}

	// Hàm này dùng để sinh giá trị ngẫu nhiên cho cả 2 mảng
	public void generateValue() {
		Random r = new Random();
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				matrixA[i][j] = r.nextInt(10);
				matrixB[i][j] = r.nextInt(10);
			}
		}
	}

	// In ra mang
	public void printMatrix(int[][] matrix) {
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
			}
			// Tự động in nguyên một hàng dưới dạng [ số, số, số ]
			System.out.println(Arrays.toString(matrix[i]));
		}
		System.out.println("=====================");
	}

	// in ra mang A
	public void printMatrixA() {
		System.out.println("=Ma tran A=");
		printMatrix(matrixA);
	}

	// In ra mang B
	public void printMatrixB() {
		System.out.println("=Ma tran B=");
		printMatrix(matrixB);
	}

	// 1.Cong 2 ma tran
	// Tra ve 1 mang moi
	public int[][] add(int[][] matrixB) {
		int[][] re = new int[n][n];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				re[i][j] = this.matrixA[i][j] + this.matrixB[i][j];
			}
		}
		return re;
	}

	// Lop Test
	public static void main(String[] args) {
		// Khoi tao doi tuong moi voi kich thuoc n=5
		try {
			// TH 1:
			int n = 5;
			System.out.println("------Khoi tao ma tran-----");
			Array2D a = new Array2D(n);

			// TH 2:

			if (a.matrixA == null && a.matrixB == null) {
				throw new IllegalArgumentException("Loi ma tran chua cap phat vung moi");
			}
			
			// Neu on het thi chuong trinh se in ra 2 mang
			a.printMatrixA();
			a.printMatrixB();
			System.out.println("Ket qua cong cac phep toan=");
			
			//Thuc hien phep cong
			int[][] cong=a.add(a.matrixB);
			System.out.println("Phep cong A+B");
			a.printMatrix(cong);
		} catch (IllegalArgumentException e) {
			// khoi nay bat loi khi n<=0
			System.out.println("Xay ra error:" + e.getMessage());
		} catch (NullPointerException e) {
			// khối này bắt lỗi khi mảng bị null
			System.out.println("Xay ra error vung nho: " + e.getMessage());
		} catch (Exception e) {
			// khoi nay bat loi khi xra tinh huong khong co trong ltrinh
			System.out.println("Xay ra error exception:" + e.getMessage());
		}
	}
}
