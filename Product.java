package Task1;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Product{
	// id => ma san pham
		private long id;
		// name => ten san pham
		private String name;
		// category => loại sản phẩm
		private String category;
		private double price;

		// price => giá san pham
		// Tạo 1 constructor khai báo hàm

		public Product(String name, String category, double price) {
			this.name = name;
			this.category = category;
			this.price = price;
		}

		public boolean isHigherPrice(double threshold) {
			// TODO Auto-generated method stub
			return false;
		}


		public boolean samecategory(String category) {
			// TODO Auto-generated method stub
			return false;
		}
		public boolean hasHigherPrice(double price) {
			return false;
		}
		public Product decreasePrice(double percent) {
			return new Product(name, category, percent * (1-percent));
			
		}
		public double  getPrice() {
			return price;
		}
		public String getCategory() {
			return category;
		}
		
}