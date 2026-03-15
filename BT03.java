import java.util.Scanner;
import java.util.Arrays;

public class BT03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] plates = null;
        int choice;
        
        String plateRegex = "^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$";

        do {
            System.out.println("\n**************** QUẢN LÝ BIỂN SỐ XE ****************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng biển số cần thêm: ");
                    int n = Integer.parseInt(scanner.nextLine());
                    plates = new String[n];
                    for (int i = 0; i < n; i++) {
                        while (true) {
                            System.out.print("Nhập biển số thứ " + (i + 1) + " (VD: 30F-123.45): ");
                            String temp = scanner.nextLine().toUpperCase();
                            if (temp.matches(plateRegex)) {
                                plates[i] = temp;
                                break;
                            } else {
                                System.out.println("Định dạng sai! Vui lòng nhập lại.");
                            }
                        }
                    }
                    break;
                case 2:
                    if (plates != null) System.out.println("Danh sách: " + Arrays.toString(plates));
                    break;
                case 3:
                    System.out.print("Nhập biển số cần tìm: ");
                    String search = scanner.nextLine().toUpperCase();
                    boolean found = false;
                    for (String p : plates) {
                        if (p.equals(search)) {
                            System.out.println("Tìm thấy biển số: " + p);
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Không tìm thấy!");
                    break;
                case 4:
                    System.out.print("Nhập mã tỉnh cần lọc (VD: 30): ");
                    String provinceCode = scanner.nextLine();
                    System.out.println("Các biển số thuộc mã tỉnh " + provinceCode + ":");
                    for (String p : plates) {
                        if (p.startsWith(provinceCode)) {
                            System.out.println(p);
                        }
                    }
                    break;
                case 5:
                    if (plates != null) {
                        Arrays.sort(plates);
                        System.out.println("Đã sắp xếp tăng dần.");
                    }
                    break;
                case 6:
                    System.out.println("Tạm biệt!");
                    break;
            }
        } while (choice != 6);
    }
}