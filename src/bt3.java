import java.util.Scanner;
import java.util.regex.Pattern;

public class bt3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập mật khẩu
        System.out.print("Nhập mật khẩu: ");
        String password = scanner.nextLine();

        // Biểu thức chính quy kiểm tra mật khẩu
        String regex =
                "^(?=.*[a-z])" +        // ít nhất 1 chữ thường
                        "(?=.*[A-Z])" +          // ít nhất 1 chữ hoa
                        "(?=.*\\d)" +            // ít nhất 1 chữ số
                        "(?=.*[@#$!%])" +        // ít nhất 1 ký tự đặc biệt
                        ".{8,}$";                 // ít nhất 8 ký tự

        boolean isValid = Pattern.matches(regex, password);

        // Kết quả
        if (isValid) {
            System.out.println("Mật khẩu hợp lệ");
        } else {
            System.out.println("Mật khẩu không hợp lệ");
        }

        scanner.close();
    }
}
