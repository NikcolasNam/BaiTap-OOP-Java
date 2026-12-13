package Task1;

public class OrderItem {
	    // p là  sản phẩm được chọn
	    private Product p;
	    // amount là số lượng sản phẩm 
	    private int amount;

	    // Constructor khởi tạo đối tượng OrderItem
	    public OrderItem(Product p, int amount) {
	        this.p = p;
	        this.amount = amount;
	    }

	    // Getter để truy xuất dữ liệu
	    public Product getP() {
	        return p;
	    }
	    // Setter cập nhật dữ liệu
	    public void setP(Product p) {
	        this.p = p;
	    }
	    //Getter dùng để truy xuất data
	    public int getAmount() {
	        return amount;
	    }
	    //Setter dùng để cập nhật data
	    public void setAmount(int amount) {
	        this.amount = amount;
	    }
	}

