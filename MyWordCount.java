package BT;

	import java.io.IOException;
	import java.nio.file.Files;
	import java.nio.file.Paths;
	import java.util.*;
	import java.util.function.Function;
	import java.util.stream.Collectors;
	import java.util.stream.Stream;

	public class MyWordCount {

		private Map<String, Long> wordcounts = new LinkedHashMap<>();

		// Hàm đọc file và đếm từ (Sử dụng Java 8 Stream)
		public void readAndCountWords(String filePath) {
			try (Stream<String> lines = Files.lines(Paths.get(filePath))) {
				this.wordcounts = lines
						// Tách từ bằng khoảng trắng và các dấu câu cơ bản
						.flatMap(line -> Arrays.stream(line.split("\\s+|(?=[\\p{Punct}])|(?<=[\\p{Punct}])")))
						.map(String::trim).filter(word -> !word.isEmpty())
						// Nếu muốn không phân biệt chữ hoa/thường, hãy bỏ comment dòng dưới:
						// .map(String::toLowerCase)
						.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, // Giữ nguyên thứ tự xuất
																								// hiện ban đầu
								Collectors.counting()));
			} catch (IOException e) {
				System.err.println("Không thể đọc file: " + e.getMessage());
			}
		}

		// 1. Lấy danh sách định dạng Word-Count
		public String getWordCounts() {
			return wordcounts.entrySet().stream().map(e -> e.getKey() + "-" + e.getValue())
					.collect(Collectors.joining(" "));
		}

		// 2. Lấy tập hợp từ xuất hiện ĐÚNG 1 LẦN
		public List<String> getUniqueWords() {
			return wordcounts.entrySet().stream().filter(e -> e.getValue() == 1)
					.map(Map.Entry::getKey)
					.collect(Collectors.toList());
		}

		// 3. Lấy tập hợp các từ PHÂN BIỆT (Danh sách các từ không trùng)
		public Set<String> getDistinctWords() {
			return wordcounts.keySet();
		}

//		// 4. Xuất danh sách sắp xếp từ A-Z (Trả về Set<String>)
//		public Set<String> exportMyWordCounts() {
//		    return new TreeSet<>(wordcounts.keySet()); 
//		    // TreeSet sẽ tự động sắp xếp các từ (String) theo thứ tự A-Z
//		}
	    
		//4.TH:Xuất danh sách sắp xếp từ A-Z( kieu MyWordCount)
		// Thêm 2 thuộc tính và Constructor này vào ngay đầu Class MyWordCount của bạn:
	    private String word;
	    private long count;

	    public MyWordCount() {} // Constructor mặc định cho hàm main/đọc file cũ

	    public MyWordCount(String word, long count) { // Constructor để đóng gói dữ liệu
	        this.word = word;
	        this.count = count;
	    }

	    public String getWord() { return this.word; } // Hàm lấy từ để so sánh A-Z

	 
	    	// 4. Xuất danh sách sắp xếp từ A-Z (Dùng class WordCount mới gởi)
	    	public Set<WordCount> exportMyWordCounts() {
	    	    return wordcounts.entrySet().stream()
	    	            // Đóng gói String và Long (ép về int) thành đối tượng WordCount
	    	            .map(e -> new WordCount(e.getKey(), e.getValue().intValue())) 
	    	            // Gom tất cả vào một TreeSet để tự động sắp xếp A-Z
	    	            .collect(Collectors.toCollection(() -> new TreeSet<>(
	    	                    Comparator.comparing(WordCount::getWord)
	    	            )));
	    	}



		// 5. Xuất danh sách giảm dần theo số lần xuất hiện
		public String exportWordCountsOrderByOccurence() {
			return wordcounts.entrySet().stream().sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue())) // Giảm dần
					.map(e -> e.getKey() + "-" + e.getValue()).collect(Collectors.joining(" "));
		}

		// 6. Lọc xóa các từ bắt đầu bằng tiền tố (prefix)
		public String filterWords(String prefix) {
			return wordcounts.entrySet().stream().filter(e -> !e.getKey().startsWith(prefix))
					.map(e -> e.getKey() + "-" + e.getValue()).collect(Collectors.joining(" "));
		}

		public static void main(String[] args) {
			// 1. Khởi tạo đúng lớp WorldCount 
			MyWordCount counter = new MyWordCount();

			// Đọc dữ liệu từ file trong thư mục Data
			counter.readAndCountWords("Data/hamlet.txt");

			System.out.println("=== BẮT ĐẦU CHẠY KIỂM THỬ VỚI JAVA 8 ===");

			// 2: Gọi đúng các tên hàm của lớp WorldCount
			System.out.println("1. Danh sách getWordCounts(): " + counter.getWordCounts());
			System.out.println("2. Tập hợp getUniqueWords() (Xuất hiện đúng 1 lần): " + counter.getUniqueWords());
			System.out.println("3. Tập hợp getDistinctWords() (Các từ phân biệt): " + counter.getDistinctWords());
			System.out.println("4. Xuất danh sách exportWordCounts() (Sắp xếp A-Z): " + counter.exportMyWordCounts());
			System.out.println("5. Xuất danh sách exportWordCountsOrderByOccurence() (Giảm dần số lần): "
					+ counter.exportWordCountsOrderByOccurence());
			System.out.println("6. Thực hiện filterWords(\"A\"): " + counter.filterWords("A"));

			System.out.println("=== KIỂM THỬ HOÀN TẤT ===");
		}

		private static <T extends Object> double getWord(T t1) {
			return 0;
		}
}
