lass Solution {
    // nums1: mảng 1 có độ dài m + n (m phần tử thật ở đầu, n số 0 ở cuối để chứa mảng 2)
    // m: số lượng phần tử thực sự của nums1
    // nums2: mảng 2 có n phần tử
    // n: số lượng phần tử của nums2
public void merge(int[] nums1, int m, int[] nums2, int n) {
  //Bước 1: Đặt 3 con trỏ (biến chỉ vị trí) ở cuối các vùng dữ liệu
  int i = m -1   
  // Con trỏ trỏ vào phần tử thật cuối cùng của nums1
  int j = n - 1;     
        // Con trỏ trỏ vào phần tử cuối cùng của nums2
  int k = m + n - 1; 
        // Con trỏ trỏ vào ô trống cuối cùng của nums1 (nơi sẽ điền kết quả)
        // Bước 2: Chạy vòng lặp cho đến khi nào duyệt hết toàn bộ phần tử của nums2
        // (Vì mục tiêu là nhét hết nums2 vào nums1, nên hết j là xong việc)
        
  while (j >= 0) {
        
        // Kiểm tra: nums1 vẫn còn phần tử để so sánh (i >= 0) 
            // VÀ số ở nums1 lớn hơn số ở nums2
            
  if (i >= 0 && nums1[i] > nums2[j]) {
                
                // Lấy số lớn hơn (từ nums1) đặt vào vị trí k
                // Sau đó tự động giảm cả k và i đi 1 đơn vị để lùi về trước
  nums1[k--] = nums1[i--];
                
  } else {
                // Ngược lại (nums2[j] lớn hơn/bằng nums1[i], HOẶC nums1 đã hết số để so sánh i < 0)
                // Lấy số từ nums2 đặt vào vị trí k, sau đó lùi cả k và j về trước
  nums1[k--] = nums2[j--];
            }
        }
    }
        //Khi nào dùng merge sorted
      // • Bài toán gộp 2 danh sách đã sắp xếp: Như gộp danh sách điểm thi, lịch sử giao dịch theo thời gian từ 2 nguồn khác nhau.
      // • Nền tảng của thuật toán Merge Sort: Đây chính là bước cốt lõi của thuật toán sắp xếp trộn (Merge Sort) rất phổ biến trong cấu trúc dữ liệu và giải thuật.
      // • Kỹ thuật Hai Con Trỏ (Two Pointers): Dùng khi cần xử lý mảng tại chỗ (in-place) để tiết kiệm RAM thay vì tạo mảng phụ.
