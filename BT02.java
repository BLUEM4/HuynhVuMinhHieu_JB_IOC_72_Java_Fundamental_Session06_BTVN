import java.util.Scanner;

public class BT02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fullName = "", email = "", phone = "", password = "";
        int choice;

        do {
            System.out.println("\n**************** QUẢN LÝ NGƯỜI DÙNG ****************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập họ tên: "); fullName = scanner.nextLine();
                    System.out.print("Nhập email: "); email = scanner.nextLine();
                    System.out.print("Nhập số điện thoại: "); phone = scanner.nextLine();
                    System.out.print("Nhập mật khẩu: "); password = scanner.nextLine();
                    break;
                case 2:
                    fullName = formatFullName(fullName);
                    System.out.println("Họ tên sau chuẩn hóa: " + fullName);
                    break;
                case 3:
                    validate(email, "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$", "Email");
                    break;
                case 4:
                    validate(phone, "^(03|05|07|08|09|01[2|6|8|9])+\\d{8}$", "Số điện thoại");
                    break;
                case 5:
                    validate(password, "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%!]).{8,}$", "Mật khẩu");
                    break;
                case 6:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 6);
    }

    // Hàm chuẩn hóa họ tên (Viết hoa chữ cái đầu mỗi từ)
    public static String formatFullName(String str) {
        if (str == null || str.isEmpty()) return "";
        String[] words = str.trim().toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(Character.toUpperCase(w.charAt(0)))
                    .append(w.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }

    // Hàm validate dùng chung cho đỡ lặp code
    public static void validate(String data, String regex, String type) {
        if (data.matches(regex)) {
            System.out.println(type + " hợp lệ.");
        } else {
            System.out.println(type + " không hợp lệ!");
        }
    }
}