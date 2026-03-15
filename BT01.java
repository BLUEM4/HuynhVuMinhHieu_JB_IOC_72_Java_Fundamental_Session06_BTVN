import java.util.Scanner;
import java.util.Arrays;
//  Luyện tập ] Quản lý điểm SV
public class BT01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] scores = null;
        int choice;

        do {
            System.out.println("\n**************** QUẢN LÝ ĐIỂM SV ****************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    int n = Integer.parseInt(scanner.nextLine());
                    scores = new double[n];
                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhập điểm sinh viên thứ " + (i + 1) + ": ");
                        scores[i] = Double.parseDouble(scanner.nextLine());
                    }
                    break;
                case 2:
                    if (checkData(scores)) System.out.println("Danh sách điểm: " + Arrays.toString(scores));
                    break;
                case 3:
                    if (checkData(scores)) calculateAverage(scores);
                    break;
                case 4:
                    if (checkData(scores)) findMaxMin(scores);
                    break;
                case 5:
                    if (checkData(scores)) countPassFail(scores);
                    break;
                case 6:
                    if (checkData(scores)) {
                        Arrays.sort(scores);
                        System.out.println("Đã sắp xếp điểm tăng dần.");
                    }
                    break;
                case 7:
                    if (checkData(scores)) countExcellent(scores);
                    break;
                case 8:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 8);
    }


    public static boolean checkData(double[] scores) {
        if (scores == null) {
            System.out.println("Vui lòng nhập danh sách điểm trước (Chọn 1)!");
            return false;
        }
        return true;
    }

    public static void calculateAverage(double[] scores) {
        double sum = 0;
        for (double s : scores) sum += s;
        System.out.printf("Điểm trung bình: %.2f\n", (sum / scores.length));
    }

    public static void findMaxMin(double[] scores) {
        double max = scores[0], min = scores[0];
        for (double s : scores) {
            if (s > max) max = s;
            if (s < min) min = s;
        }
        System.out.println("Điểm cao nhất: " + max + " | Điểm thấp nhất: " + min);
    }

    public static void countPassFail(double[] scores) {
        int pass = 0, fail = 0;
        for (double s : scores) {
            if (s >= 5) pass++;
            else fail++;
        }
        System.out.println("Số SV đạt (>=5): " + pass + " | Số SV trượt (<5): " + fail);
    }

    public static void countExcellent(double[] scores) {
        int count = 0;
        for (double s : scores) {
            if (s >= 8) count++;
        }
        System.out.println("Số lượng SV Giỏi & Xuất sắc (>=8): " + count);
    }
}