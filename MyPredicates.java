package BT;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Predicate;

public class MyPredicates {

	// 1. Phương thức xóa các phần tử thỏa mãn điều kiện p
	public static <T> void remove(Collection<T> coll, Predicate<T> p) {
		if (coll == null || p == null)
			return;
		Iterator<T> iterator = coll.iterator();
		while (iterator.hasNext()) {
			if (p.test(iterator.next())) {
				iterator.remove();
			}
		}
	}

	// 2. Phương thức giữ lại các phần tử thỏa mãn điều kiện p (xóa phần tử làm p
	// sai)
	public static <T> void retain(Collection<T> coll, Predicate<T> p) {
		if (coll == null || p == null)
			return;
		Iterator<T> iterator = coll.iterator();
		while (iterator.hasNext()) {
			if (!p.test(iterator.next())) {
				iterator.remove();
			}
		}
	}

	// 3. Phương thức thu thập các phần tử thỏa điều kiện p vào một Set duy nhất
	public static <T> Set<T> collect(Collection<T> coll, Predicate<T> p) {
		Set<T> result = new HashSet<>();
		if (coll == null || p == null)
			return result;
		for (T obj : coll) {
			if (p.test(obj)) {
				result.add(obj);
			}
		}
		return result;
	}

	// 4. Phương thức tìm vị trí (index) đầu tiên thỏa mãn điều kiện p
	public static <T> int find(Collection<T> coll, Predicate<T> p) {
		if (coll == null || p == null)
			return -1;
		int index = 0;
		for (T obj : coll) {
			if (p.test(obj)) {
				return index;
			}
			index++;
		}
		return -1;
	}

	// Lớp Predicate kiểm tra số chẵn (Thêm static để khởi tạo dễ dàng trong main)
	public static class Even implements Predicate<Integer> {
		@Override
		public boolean test(Integer i) {
			return (i % 2 == 0);
		}
	}

	// Hàm Main kiểm thử toàn bộ logic
	public static void main(String[] args) {
		// Khởi tạo bộ lọc số chẵn
		Even isEven = new Even();

		System.out.println("=== Bắt đầu chạy kiểm thử MyPredicates ===");

		// 1. Kiểm thử phương thức find()
		Collection<Integer> list1 = new ArrayList<>(Arrays.asList(1, 3, 5, 8, 9, 10));
		System.out.println("1. Index đầu tiên là số chẵn: " + MyPredicates.find(list1, isEven));
		// Đầu ra mong muốn: 3 (vì số 8 ở vị trí index 3)

		// 2. Kiểm thử phương thức collect()
		Collection<Integer> list2 = new ArrayList<>(Arrays.asList(1, 2, 2, 3, 4, 4, 5));
		Set<Integer> evenSet = MyPredicates.collect(list2, isEven);
		System.out.println("2. Tập hợp các số chẵn duy nhất: " + evenSet);
		// Đầu ra mong muốn: [2, 4] (đã được lọc trùng nhờ Set)

		// 3. Kiểm thử phương thức remove()
		Collection<Integer> list3 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));
		MyPredicates.remove(list3, isEven);
		System.out.println("3. Sau khi xóa số chẵn: " + list3);
		// Đầu ra mong muốn: [1, 3, 5]

		// 4. Kiểm thử phương thức retain()
		Collection<Integer> list4 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));
		MyPredicates.retain(list4, isEven);
		System.out.println("4. Sau khi giữ lại số chẵn: " + list4);
		// Đầu ra mong muốn: [2, 4, 6]

		System.out.println("=== Kiểm thử hoàn tất ===");
	}
}
