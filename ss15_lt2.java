package ss15;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ss15_lt2 {
    public static SubjectManager<Subject> subjectManager = new SubjectManager<>();
    public static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static class Subject {
        private String code;
        private String name;
        private int credits;
        private LocalDate startDate;
        public Subject(String code, String name, int credits, LocalDate startDate) {
            this.code = code;
            this.name = name;
            this.credits = credits;
            this.startDate = startDate;
        }
        public String getCode() {return code;}
        public String getName() {return name;}
        public int getCredits() {return credits;}
        public LocalDate getStartDate() {return startDate;}
        public void setCode(String code) {this.code = code;}
        public void setName(String name) {this.name = name;}
        public void setCredits(int credits) {this.credits = credits;}
        public void setStartDate(LocalDate startDate) {this.startDate = startDate;}
        @Override
        public String toString(){
            return null;
        }
    }

    public static class SubjectManager<T> {
        private List<T> subjects;

        public void addSubject(T item){
            subjects.add(item);
        }

        public void display(){
            for(T subject:subjects){
                System.out.println(subject);
            }
        }

        public void searchByName(String name){
            subjects.stream()
                    .filter(m -> m instanceof Subject && ((Subject)m).getName().equalsIgnoreCase(name))
                    .forEach(System.out::println);
        }

        public void fillByCredits(int credits){
            for(T subject:subjects){
                if(subject instanceof Subject && ((Subject)subject).getCredits() == credits){
                    System.out.println(credits);
                }
            }
        }
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("\n---- QUẢN LÝ MÔN HỌC/DỰ ÁN ----");
                System.out.println("1. Thêm | 2. Sửa | 3. Xóa | 4. Hiển thị | 5. Tìm kiếm | 6. Lọc | 7. Thoát");
                System.out.print("Chọn: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1: inputSubjects(sc); break;
                    case 2: updateSubjects(sc); break;
                    case 3: removeSubjects(sc); break;
                    case 4: subjectManager.display(); break;
                    case 5:
                        System.out.print("Nhập tên cần tìm: ");
                        subjectManager.searchByName(sc.nextLine());
                        break;
                    case 6:
                        System.out.print("Nhập số tín chỉ để lọc: ");
                        subjectManager.fillByCredits(Integer.parseInt(sc.nextLine()));
                        break;
                    case 7:
                        System.out.println("Thoát chương trình.");
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (NumberFormatException e) {
                System.err.println("Lỗi: Vui lòng nhập số!");
            } catch (DateTimeParseException e) {
                System.err.println("Lỗi: Định dạng ngày sai (dd/MM/yyyy)!");
            } catch (Exception e) {
                System.err.println("Lỗi không xác định: " + e.getMessage());
            }
        }
    }

    public static void inputSubjects(Scanner sc) {
        System.out.println("Nhập mã: ");
        String code = sc.nextLine();
        System.out.println("Nhập tên: ");
        String name = sc.nextLine();
        System.out.println("Nhập tín chỉ: ");
        int credits = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập ngày bắt đầu: ");
        LocalDate startDate = LocalDate.parse(sc.nextLine(), formatter);

        subjectManager.addSubject(new Subject(code, name, credits, startDate));
        System.out.println("Thêm thành công!");
    }

    public static void removeSubjects(Scanner sc) {
        System.out.println("Nhập mã cần xóa: ");
        String code = sc.nextLine();
        boolean removed = subjectManager.subjects.removeIf(s -> s.getCode().equalsIgnoreCase(code));

        if (removed) {
            System.out.println("Xóa thành công môn học mã: " + code);
        } else {
            System.out.println("Không tìm thấy dự án/môn học với mã: " + code);
        }
    }

    public static void updateSubjects(Scanner sc) {
        System.out.print("Nhập mã dự án cần sửa: ");
        String code = sc.nextLine();
        Subject found = null;

        for (Subject s : subjectManager.subjects) {
            if (s.getCode().equalsIgnoreCase(code)) {
                found = s;
                break;
            }
        }

        if (found != null) {
            System.out.println("Đang sửa mã: " + code + ". Để trống nếu không muốn thay đổi.");

            System.out.print("Tên mới: ");
            String name = sc.nextLine();
            if (!name.isEmpty()) found.setName(name);

            System.out.print("Số tín chỉ mới: ");
            String creditsStr = sc.nextLine();
            if (!creditsStr.isEmpty()) found.setCredits(Integer.parseInt(creditsStr));

            System.out.print("Ngày bắt đầu mới (dd/MM/yyyy): ");
            String dateStr = sc.nextLine();
            if (!dateStr.isEmpty()) found.setStartDate(LocalDate.parse(dateStr, formatter));

            System.out.println("Cập nhật thành công!");
        } else {
            System.out.println("Không tìm thấy mã dự án này!");
        }
    }
}
