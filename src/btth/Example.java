package btth;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Example {
    private Scanner sc = new Scanner(System.in);

    // Số nguyên
    public int getInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int n = sc.nextInt();
                if (n < 0) throw new Exception("Phải là số nguyên dương!");
                return n;
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Vui lòng nhập số, không nhập chữ!");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
                sc.nextLine();
            }
        }
    }

    // SỐ Thực
    public double getDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                double d = sc.nextDouble();
                return d;
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Định dạng số thực không hợp lệ!");
                sc.nextLine();
            }
        }
    }

    // 3. Nhập ký tự (char)
    public char getChar(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.next();
            if (input.length() == 1) {
                return input.charAt(0);
            }
            System.out.println("Lỗi: Chỉ được nhập 1 ký tự duy nhất!");
        }
    }


}

/**
 * Tạo ra các phươngthuwcs nhập  và trả về các giá trị gồm
 * 1. Số nguyên (int, byte, short, long)
 * 2. Số thực (double, float)
 * 3. lí tự và chuỗi
 * 4. boolean
 * <p>
 * Lưu ý: xử lý hết lỗi (ngoại lệ) sinh ra khi nhập, nếu không đúng thì nhập lại
 */







