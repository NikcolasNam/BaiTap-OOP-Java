package Lab8;

import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.FlowLayout;
import java.util.Arrays;

public class APP {
    public int[] getConcatenation(int[] num) {
        // Kiểm tra mảng đầu vào null hoặc rỗng TRƯỚC khi lấy độ dài
        if (num == null || num.length == 0) {
            return new int[0];
        }

        int n = num.length;
        int[] arr = new int[2 * n]; // Tạo mảng nối dài gấp đôi (VD: num dài 3 => arr dài 6)

        for (int i = 0; i < n; i++) {
            arr[i] = num[i];       // Điền vào nửa đầu mảng (VD: Index = 0, 1, 2)
            arr[i + n] = num[i];   // Điền vào nửa sau mảng (VD: Index = 3, 4, 5)
        }
        return arr;
    }

    public static void main(String[] args) {
        // --- PHẦN 1: GỌI THỬ HÀM NỐI MẢNG ĐỂ KIỂM TRA KẾT QUẢ ---
        APP app = new APP();
        int[] testNum = {1, 2, 1};
        System.out.println("Mang truoc khi noi"+" = " + Arrays.toString(testNum));
        int[] ketQua = app.getConcatenation(testNum);
        System.out.println("Mảng sau khi nối: " + Arrays.toString(ketQua));

        // --- PHẦN 2: TẠO GIAO DIỆN JFRAME ---
        JFrame j = new JFrame();
        j.setTitle("App cua Nam"); // Tiêu đề
        j.setSize(400, 300);       // Kích cỡ

        // Lưu ý: setLocationRelativeTo(null) sẽ ghi đè lên setLocation(400, 500)
        j.setLocationRelativeTo(null); // Căn chỉnh giữa màn hình

        // Set layout
        FlowLayout flowlayout1 = new FlowLayout(FlowLayout.LEFT, 40, 60);
        j.setLayout(flowlayout1);

        // Tạo các nút bấm
        JButton j1 = new JButton("A");
        JButton j2 = new JButton("B");
        JButton j3 = new JButton("C");
        JButton j4 = new JButton("D");

        // Thêm thành phần vào cửa sổ
        j.add(j1);
        j.add(j2);
        j.add(j3);
        j.add(j4);

        j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Thoát chương trình khi đóng cửa sổ
        j.setVisible(true); // Hiển thị cửa sổ
    }
}
