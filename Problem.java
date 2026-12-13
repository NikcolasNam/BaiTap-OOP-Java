package MyArrays;

public class Problem {
	// Thuật toán Sắp xếp Chọn (Selection Sort) - Hoạt động chính xác
	public static void selectionSorted(int[] array) {
		for (int i = 0; i < array.length - 1; i++) { // Chạy đến length - 1 là đủ
			int minindex = i;
			for (int j = i + 1; j < array.length; j++) {
				if (array[minindex] > array[j]) {
					minindex = j;
				}
			}
			swap(array, i, minindex);
		}
	}

	// Hàm đổi chỗ hai phần tử
	private static void swap(int[] array, int i, int j) {
		int temp = array[i];
		array[i] = array[j];
		array[j] = temp;
	}

	// Thuật toán Sắp xếp Nổi bọt (Bubble Sort) 
	public static void bubbleSort(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			boolean swapped = false;
			for (int j = 0; j < arr.length - 1 - i; j++) {
				// Đưa logic swap vào đúng bên trong block if
				if (arr[j] > arr[j + 1]) {
					swap(arr, j, j + 1);
					swapped = true;
				}
			}
			// Đặt câu lệnh break vào đúng phạm vi của vòng lặp bên ngoài
			if (!swapped) {
				break;
			}
		}
	}

	public static void main(String[] args) {
		// Kiểm tra Selection Sort
		int[] arr1 = { 1, 3, 4, 2 };
		System.out.print("Mảng trước khi xếp: 1 3 4 2\nKết quả Selection Sort: ");
		selectionSorted(arr1);
		for (int i : arr1) {
			System.out.print(i + " ");
		}

		System.out.println(); // Xuống dòng

		// Kiểm tra Bubble Sort
		int[] arr2 = { 1, 3, 4, 2 };
		System.out.print("Kết quả Bubble Sort: ");
		bubbleSort(arr2);
		for (int i : arr2) {
			System.out.print(i + " ");
		}
	}
}
