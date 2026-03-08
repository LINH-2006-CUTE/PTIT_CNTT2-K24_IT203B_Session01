package btth;

import java.util.Scanner;

public class Main {
    /**
     * Tạo ra các phươngthuwcs nhập  và trả về các giá trị gồm
     * 1. Số nguyên (int, byte, short, long)
     * 2. Số thực (double, float)
     * 3. lí tự và chuỗi
     * 4. boolean
     * <p>
     * Lưu ý: xử lý hết lỗi (ngoại lệ) sinh ra khi nhập, nếu không đúng thì nhập lại
     */

    private static Scanner input() {
        return new Scanner(System.in);
    }

    public static int inputPositive(String title) {
        System.out.println(title);

        while (true) {
            try {
                int value = Integer.parseInt(input().nextLine());
                if (value <= 0) {
                    System.out.println("Phai nhap so nguyen duong");
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Loi: Phai nhap so nguyen");
            }

        }
    }
}