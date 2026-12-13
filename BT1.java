package MyArrays;

import java.util.Arrays;
import java.util.Random;

public class BT1 {
    private int[] array;

    public BT1(int[] array) {
        this.array = array;
    }

    // Tìm kiếm tuyến tính bằng vòng lặp
    public int iterativeLinearSearch(int target) {
        for (int i = 0; i < array.length; i++) {
            if (target == array[i]) {
                return i;
            }
        }
        return -1;
    }

    // 1.1: Tìm kiếm tuyến tính bằng đệ quy
    public int recursiveLinearSearch(int target) {
        return recursiveLinearSearchHelp(target, 0);
    }

    private int recursiveLinearSearchHelp(int target, int i) {
        if (i == array.length) {
            return -1;
        } else if (array[i] == target) {
            return i;
        } else {
            return recursiveLinearSearchHelp(target, i + 1); 
        }
    }

    // 1.2: Tìm kiếm nhị phân bằng vòng lặp (Mảng TĂNG DẦN)
    public int iterativeBinarySearch(int target) {
        if (this.array == null || this.array.length == 0) return -1;
        int low = 0;
        int high = array.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int num = array[mid];
            if (num == target) return mid;
            else if (num < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
        
    // 1.3: Tìm kiếm nhị phân bằng vòng lặp (Mảng GIẢM DẦN)
    public int iterativeBinarySearchDescending(int target) {
        if (this.array == null || this.array.length == 0) return -1;
        
        int low = 0;
        int high = array.length - 1;
        
        while (low <= high) {
            int mid = (low + high) / 2;
            int num = array[mid];
            
            if (num == target) {
                return mid; 
            } 
            else if (num < target) {
                high = mid - 1;  // Mảng giảm dần: số lớn nằm bên trái
            } 
            else {
                low = mid + 1;   // Mảng giảm dần: số bé nằm bên phải
            }
        }
        return -1; 
    }
        // =============================================================
        // Task 2.1: Selection Sort (Sắp xếp tăng dần)
        // =============================================================
        public static void selectionSort(int[] array) {
            int n = array.length;
            for (int i = 0; i < n - 1; i++) {
                int minIdx = i;
                for (int j = i + 1; j < n; j++) {
                    if (array[j] < array[minIdx]) {
                        minIdx = j;
                    }
                }
                // Hoán đổi phần tử nhỏ nhất với phần tử đầu tiên của mảng chưa sắp xếp
                int temp = array[minIdx];
                array[minIdx] = array[i];
                array[i] = temp;
            }
        }

        // =============================================================
        // Task 2.2: Bubble Sort (Sắp xếp tăng dần)
        // =============================================================
        public static void bubbleSort(int[] array) {
            int n = array.length;
            boolean swapped;
            for (int i = 0; i < n - 1; i++) {
                swapped = false;
                for (int j = 0; j < n - i - 1; j++) {
                    if (array[j] > array[j + 1]) {
                        // Hoán đổi
                        int temp = array[j];
                        array[j] = array[j + 1];
                        array[j + 1] = temp;
                        swapped = true;
                    }
                }
                // Nếu vòng lặp bên trong không có hoán đổi nào, mảng đã được sắp xếp
                if (!swapped) break;
            }
        }

        // =============================================================
        // Task 2.3: Insertion Sort (Sắp xếp tăng dần)
        // =============================================================
        public static void insertionSort(int[] array) {
            int n = array.length;
            for (int i = 1; i < n; ++i) {
                int key = array[i];
                int j = i - 1;

                // Di chuyển các phần tử có giá trị lớn hơn key về sau một vị trí
                while (j >= 0 && array[j] > key) {
                    array[j + 1] = array[j];
                    j = j - 1;
                }
                array[j + 1] = key;
            }
        }

        // =============================================================
        // Task 2.4: Merge Sort (Sắp xếp GIẢM DẦN theo yêu cầu đề bài)
        // =============================================================
        public static void mergeSort(int[] array) {
            if (array.length < 2) return;
            mergeSortHelper(array, 0, array.length - 1);
        }

        private static void mergeSortHelper(int[] array, int first, int last) {
            if (first < last) {
                int middle = (first + last) / 2;
                mergeSortHelper(array, first, middle);
                mergeSortHelper(array, middle + 1, last);
                mergeDescending(array, first, middle, last);
            }
        }

        private static void mergeDescending(int[] array, int first, int middle, int last) {
            int n1 = middle - first + 1;
            int n2 = last - middle;

            int[] left = new int[n1];
            int[] right = new int[n2];

            System.arraycopy(array, first, left, 0, n1);
            System.arraycopy(array, middle + 1, right, 0, n2);

            int i = 0, j = 0, k = first;
            // Chú ý dấu '<' đổi thành '>' để sắp xếp GIẢM DẦN (Descending)
            while (i < n1 && j < n2) {
                if (left[i] >= right[j]) {
                    array[k] = left[i];
                    i++;
                } else {
                    array[k] = right[j];
                    j++;
                }
                k++;
            }

            while (i < n1) {
                array[k] = left[i];
                i++;
                k++;
            }
            while (j < n2) {
                array[k] = right[j];
                j++;
                k++;
            }
        }

        // =============================================================
        // Task 2.5: Quick Sort (Sắp xếp tăng dần với các chiến lược chọn Pivot)
        // =============================================================
        
        // Mặc định sử dụng Median-of-Three làm chiến lược chính
        public static void quickSort(int[] array) {
            quickSortHelper(array, 0, array.length - 1, PivotStrategy.MEDIAN_OF_THREE);
        }

        // Định nghĩa enum để dễ dàng chuyển đổi chiến lược kiểm tra hiệu năng
        public enum PivotStrategy { FIRST, LAST, RANDOM, MEDIAN_OF_THREE }

        public static void quickSort(int[] array, PivotStrategy strategy) {
            quickSortHelper(array, 0, array.length - 1, strategy);
        }

        private static void quickSortHelper(int[] array, int low, int high, PivotStrategy strategy) {
            if (low < high) {
                int pivotIdx = getPivotIndex(array, low, high, strategy);
                // Đưa pivot về cuối mảng trước khi thực hiện partition
                swap(array, pivotIdx, high);
                
                int pIdx = partition(array, low, high);

                quickSortHelper(array, low, pIdx - 1, strategy);
                quickSortHelper(array, pIdx + 1, high, strategy);
            }
        }

        private static int partition(int[] array, int low, int high) {
            int pivot = array[high]; 
            int i = (low - 1); 
            for (int j = low; j < high; j++) {
                if (array[j] < pivot) {
                    i++;
                    swap(array, i, j);
                }
            }
            swap(array, i + 1, high);
            return i + 1;
        }

        private static int getPivotIndex(int[] array, int low, int high, PivotStrategy strategy) {
            switch (strategy) {
                case FIRST: return getPivotFirst(low);
                case LAST: return getPivotLast(high);
                case RANDOM: return getPivotRandom(low, high);
                case MEDIAN_OF_THREE: return getPivotMedianOfThree(array, low, high);
                default: return high;
            }
        }

        private static int getPivotFirst(int low) {
            return low;
        }

        private static int getPivotLast(int high) {
            return high;
        }

        private static int getPivotRandom(int low, int high) {
            Random rand = new Random();
            return rand.nextInt(high - low + 1) + low;
        }

        private static int getPivotMedianOfThree(int[] array, int low, int high) {
            int mid = low + (high - low) / 2;
            // Sắp xếp lại 3 vị trí low, mid, high để tìm phần tử trung vị
            if (array[low] > array[mid]) swap(array, low, mid);
            if (array[low] > array[high]) swap(array, low, high);
            if (array[mid] > array[high]) swap(array, mid, high);
            return mid; // Giá trị trung vị nằm ở mid
        }
     // =============================================================
        // Task 2.6: Sinh mảng ngẫu nhiên
        // =============================================================
        // =============================================================
        private static void swap(int[] array, int i, int j) {
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
     // Task 2.7: Đánh giá và so sánh hiệu năng (Performance Evaluation)
        // =============================================================

        public static int[] getArray(int length) {
            Random rand = new Random();
            int[] array = new int[length];
            for (int i = 0; i < length; i++) {
                array[i] = rand.nextInt(1000000); // Giá trị từ 0 đến 999,999
            }
            return array;
        }
    public static void main(String[] args) {
        System.out.println("=== TEST 1.1: LINEAR SEARCH ===");
        int[] rawArray = {12, 10, 9, 45, 2, 10, 10, 45};
        BT1 t1 = new BT1(rawArray);
        System.out.println("Mảng test: " + Arrays.toString(rawArray));
        System.out.println("Tìm số 45 (Vòng lặp) -> Vị trí mong đợi: 3 | Thực tế: " + t1.iterativeLinearSearch(45));
        System.out.println("Tìm số 45 (Đệ quy)   -> Vị trí mong đợi: 3 | Thực tế: " + t1.recursiveLinearSearch(45));
        System.out.println("Tìm số 99 (Không có) -> Vị trí mong đợi: -1 | Thực tế: " + t1.recursiveLinearSearch(99));

        System.out.println("\n=== TEST 1.2: BINARY SEARCH (TĂNG DẦN) ===");
        int[] ascendingArray = {2, 9, 10, 10, 10, 12, 45, 45};
        BT1 t2 = new BT1(ascendingArray);
        System.out.println("Mảng tăng dần: " + Arrays.toString(ascendingArray));
        System.out.println("Tìm số 12 -> Vị trí mong đợi: 5  | Thực tế: " + t2.iterativeBinarySearch(12));
        System.out.println("Tìm số 2  -> Vị trí mong đợi: 0  | Thực tế: " + t2.iterativeBinarySearch(2));

        System.out.println("\n=== TEST 1.3: BINARY SEARCH (GIẢM DẦN) ===");
        int[] descendingArray = {45, 45, 12, 10, 10, 10, 9, 2};
        BT1 t3 = new BT1(descendingArray);
        System.out.println("Mảng giảm dần: " + Arrays.toString(descendingArray));
        System.out.println("Tìm số 12 -> Vị trí mong đợi: 2  | Thực tế: " + t3.iterativeBinarySearchDescending(12));
        System.out.println("Tìm số 2  -> Vị trí mong đợi: 7  | Thực tế: " + t3.iterativeBinarySearchDescending(2));
        System.out.println("Tìm số 99 -> Vị trí mong đợi: -1 | Thực tế: " + t3.iterativeBinarySearchDescending(99));
    
        int[] sizes = {1000, 5000, 10000, 50000, 75000, 100000, 500000};
        int iterations = 10;

        System.out.printf("%-10s | %-12s | %-12s | %-12s | %-12s | %-12s\n", 
                "Size", "Selection", "Bubble", "Insertion", "Merge", "Quick (Mo3)");
        System.out.println("---------------------------------------------------------------------------------------");

        for (int size : sizes) {
            long totalSelection = 0, totalBubble = 0, totalInsertion = 0, totalMerge = 0, totalQuick = 0;

            for (int iter = 0; iter < iterations; iter++) {
                int[] baseArray = getArray(size);

                // Bản sao cho từng thuật toán để đảm bảo dữ liệu đầu vào giống hệt nhau
                int[] arrSel = Arrays.copyOf(baseArray, baseArray.length);
                int[] arrBub = Arrays.copyOf(baseArray, baseArray.length);
                int[] arrIns = Arrays.copyOf(baseArray, baseArray.length);
                int[] arrMrg = Arrays.copyOf(baseArray, baseArray.length);
                int[] arrQk = Arrays.copyOf(baseArray, baseArray.length);

                // Chỉ chạy thuật toán O(N^2) với kích thước nhỏ hơn hoặc bằng 100,000 để tránh tràn bộ đệm hoặc treo máy
                if (size <= 100000) {
                    long start = System.currentTimeMillis();
                    selectionSort(arrSel);
                    totalSelection += (System.currentTimeMillis() - start);

                    start = System.currentTimeMillis();
                    bubbleSort(arrBub);
                    totalBubble += (System.currentTimeMillis() - start);

                    start = System.currentTimeMillis();
                    insertionSort(arrIns);
                    totalInsertion += (System.currentTimeMillis() - start);
                }

                // Luôn chạy thuật toán O(N log N) cho tất cả các kích thước
                long start = System.currentTimeMillis();
                mergeSort(arrMrg);
                totalMerge += (System.currentTimeMillis() - start);

                start = System.currentTimeMillis();
                quickSort(arrQk, PivotStrategy.MEDIAN_OF_THREE);
                totalQuick += (System.currentTimeMillis() - start);
            }

            // Tính thời gian chạy trung bình (ms)
            String selTime = (size <= 100000) ? (totalSelection / (double) iterations) + " ms" : "N/A";
            String bubTime = (size <= 100000) ? (totalBubble / (double) iterations) + " ms" : "N/A";
    }
}
}
