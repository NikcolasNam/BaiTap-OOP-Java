package BT;

import java.util.ArrayList;
import java.util.HashMap; // Phải import thêm thư viện HashMap chuẩn của Java
import java.util.List;
import java.util.Map;


 class CloneGraph {
    // Khởi tạo HashMap ở cấp độ class để dùng chung cho mọi lần gọi đệ quy
    private Map<Node, Node> visited = new HashMap<>();

    public Node cloneGraph(Node node) {
        // Nếu đồ thị đầu vào rỗng (null) thì trả về null luôn
        if (node == null) {
            return null;
        }

        // Kiểm tra xem node hiện tại đã từng được sao chép chưa
        if (visited.containsKey(node)) {
            // Nếu có rồi thì lấy bản sao trong Map trả về ngay (chặn vòng lặp vô hạn)
            return visited.get(node);
        }
        // Tạo một node bản sao mới với giá trị (val) giống hệt node gốc
        Node cloneNode = new Node(node.val, new ArrayList<>());

        // Lưu cặp <node gốc, node bản sao> vào Map NGAY LẬP TỨC trước khi duyệt hàng xóm
        visited.put(node, cloneNode);

        // Dùng hàm forEach của Java 8 để duyệt qua từng node hàng xóm của node gốc
        node.neighbors.forEach(neighbor -> 
            // Gọi đệ quy để lấy bản sao của hàng xóm, sau đó thêm vào danh sách kề của node bản sao
            cloneNode.neighbors.add(cloneGraph(neighbor))
        );

        // Trả về node bản sao hoàn chỉnh sau khi đã nối đủ các hàng xóm
        return cloneNode;
    }
 }