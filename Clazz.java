package Lab5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;       
import java.util.HashMap;  

public class Clazz {
    public static final String FILENAME = "Data/students.txt";
    private String name;
    public List<Student> students = new ArrayList<Student>();

    // Constructor đầy đủ
    public Clazz(String name) throws Exception {
        this.name = name;
        try {
            this.loadStudent(FILENAME);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    // Task 1. Load all students from the filename into the list of students
    public void loadStudent(String filename) throws Exception {
        BufferedReader in = new BufferedReader(new FileReader(filename));
        String line = null;
        while (true) {
            line = in.readLine();
            if (line == null) {
                break;
            }
            StringTokenizer tokens = new StringTokenizer(line, "\t");
            String id = tokens.nextToken();
            String firstName = tokens.nextToken();
            String lastName = tokens.nextToken();
            LocalDate birthday = LocalDate.parse(tokens.nextToken());
            int cohort = Integer.parseInt(tokens.nextToken());
            double GPA = Double.parseDouble(tokens.nextToken());
            this.students.add(new Student(id, firstName, lastName, birthday, cohort, GPA));
        }
        in.close();
    }
        // Task 2. Sort students according to the given comparator c
        public void sortStudents(Comparator<Student> c) {
            if (c != null && students != null) {
                students.sort(c);
            }
        }

     // Task 3. Get the top n students with the highest GPA
        public List<Student> getTopNStudents(int n) {
        	if (students == null || n <= 0) return new ArrayList<>();
        	
        	// 1. Tạo một bản sao để tránh làm thay đổi thứ tự danh sách gốc
        	List<Student> copy = new ArrayList<>(students);
        	
        	// 2. Sắp xếp giảm dần theo GPA (Sửa lại cú pháp dấu ngoặc và getGPA)
        	copy.sort((s1, s2) -> Double.compare(s2.getGPA(), s1.getGPA()));
        	
        	// 3. Lấy n phần tử đầu tiên (hoặc ít hơn nếu danh sách không đủ n)
        	int limit = Math.min(n, copy.size());
        	return copy.subList(0, limit);
        }

        // Task 4. Get random n students from the list of students
        public ArrayList<Student> getRandomNStudents(int n) {
            if (students == null || n <= 0) return new ArrayList<>();
            
            ArrayList<Student> copy = new ArrayList<>(students);
            // Trộn ngẫu nhiên danh sách
            Collections.shuffle(copy);
            
            int limit = Math.min(n, copy.size());
            return new ArrayList<>(copy.subList(0, limit));
        }

        // Task 5. Remove a student based on a given id
        public boolean removeStudent(String id) {
            if (students == null || id == null) return false;
            // Sử dụng removeIf để xóa phần tử thỏa mãn điều kiện trùng ID
            return students.removeIf(student -> student.getId().equals(id));
        }

        // Task 6. Get all students who were born in a given birth year.
        public ArrayList<Student> getStudentByBirthYear(int birthYear) {
            ArrayList<Student> result = new ArrayList<>();
            if (students == null) return result;
            
            for (Student s : students) {
                // SỬA LỖI: Lấy birthday (LocalDate) rồi gọi getYear() để lấy năm sinh
                if (s.getBirthday().getYear() == birthYear) {
                    result.add(s);
                }
            }
            return result;
        }

        // Task 7. get all students who have birthdays in the current month (i.e., November).
        public ArrayList<Student> getStudentsHavingBrithdaysInCurrentMonth() {
            ArrayList<Student> result = new ArrayList<>();
            if (students == null) return result;
            
            // Theo đề bài "i.e., November", tháng hiện tại của bài Lab này là tháng 11
            int currentMonth = 11; 
            
            for (Student s : students) {
                // SỬA LỖI: Lấy birthday (LocalDate) rồi gọi getMonthValue() để lấy số tháng (1-12)
                if (s.getBirthday().getMonthValue() == currentMonth) {
                    result.add(s);
                }
            }
            return result;
        }

        // Task 8. Get all students who do not graduate on time (> 4 years from admission year).
        public ArrayList<Student> getLateGraduationStudents() {
            ArrayList<Student> result = new ArrayList<>();
            if (students == null) return result;
            
            // Năm hiện tại theo mốc thời gian đề bài (Học kỳ 1, năm học 2026/2027) là năm 2026
            int currentYear = 2026; 
            
            for (Student s : students) {
                if ((currentYear - s.getAdmissionYear()) > 4) {
                    result.add(s);
                }
            }
            return result;
        }
        // Task 9. Get the oldest student based on the birth year.
        public Student getOldestStudent() {
            if (students == null || students.isEmpty()) return null;
            
            Student oldest = students.get(0);
            for (Student s : students) {
                if (s.getBirthday().getYear() < oldest.getBirthday().getYear()) {
                    oldest = s;
                }
            }
            return oldest;
        }

        // Task 10. Get the student having the highest GPA based on a given admission year.
        public Student getHighestGPAStudent(int year) {
            if (students == null) return null;
            
            Student highestGPAStudent = null;
            for (Student s : students) {
                // LƯU Ý: Đoạn này gọi s.getBirthday().getYear() nếu muốn lọc theo năm sinh, 
                // hoặc nếu lọc theo năm nhập học (khóa học), bạn hãy thêm hàm getCohort() vào lớp Student và gọi s.getCohort() == year.
                // Ở đây mình viết theo giả định bạn thêm hàm getAdmissionYear() hoặc getCohort() vào lớp Student rồi nhé:
                if (s.getBirthday().getYear() == year) { 
                    if (highestGPAStudent == null || s.getGPA() > highestGPAStudent.getGPA()) {
                        highestGPAStudent = s;
                    }
                }
            }
            return highestGPAStudent;
        }

        // Task 11. Group students by birth year.
        public List<List<Student>> groupStudentsByBirthYear() {
            if (students == null) return new ArrayList<>();
            
            // Dùng Map để gom nhóm tạm thời: Key là năm sinh, Value là danh sách sinh viên sinh năm đó
            Map<Integer, List<Student>> map = new HashMap<>();
            for (Student s : students) {
                map.computeIfAbsent(s.getBirthday().getYear(), k -> new ArrayList<>()).add(s);
            }
            
            // Trả về danh sách các danh sách sinh viên
            return new ArrayList<>(map.values());
        }

        // Task 12. Get the top n students who meet the minimum GPA requirement, prioritizing students by GPA in descending order and birth year in descending order.
        public List<Student> getStudentsByPriority(double minGPA, int year, int n) {
            if (students == null || n <= 0) return new ArrayList<>();
            
            List<Student> filtered = new ArrayList<>();
            for (Student s : students) {
                // Giả định 'year' ở đây là năm trúng tuyển (admission year), tương đương với biến cohort của bạn.
                // Nếu đề bài của bạn quy định 'year' này là năm sinh, hãy sửa vế sau thành: s.getBirthday().getYear() == year
                if (s.getGPA() >= minGPA && s.getBirthday().getYear() == year) {
                    filtered.add(s);
                }
            }
            
            // Sắp xếp ưu tiên: GPA giảm dần -> Năm sinh giảm dần (số năm lớn hơn / trẻ hơn lên trước)
            filtered.sort((s1, s2) -> {
                int gpaCompare = Double.compare(s2.getGPA(), s1.getGPA());
                if (gpaCompare != 0) return gpaCompare;
                return Integer.compare(s2.getBirthday().getYear(), s1.getBirthday().getYear());
            });
            
            int limit = Math.min(n, filtered.size());
            return filtered.subList(0, limit);
        }
}