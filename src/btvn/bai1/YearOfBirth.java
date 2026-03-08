package btvn.bai1;

import java.util.Scanner;

public class YearOfBirth {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";

    private static Scanner sc = new Scanner(System.in);

    public static int getYearOfBirth(String message) {
        while (true) {
            System.out.print(message);
            try {
                String rawInput = sc.nextLine();
                int year = Integer.parseInt(rawInput);
                if (year <= 0 || year > 2026) {
                    System.out.println(RED + " Lỗi: Năm sinh không hợp lệ" + RESET);
                    continue;
                }

                System.out.println(GREEN + "Nhập thành công!" + RESET);
                return year;

            } catch (NumberFormatException e) {
                System.out.println(RED + "Lỗi: Phải nhập số nguyên!!!" + RESET);
            }
        }
    }

    public static void main(String[] args) {
        int year = getYearOfBirth("Mời bạn nhập năm sinh: ");
        System.out.println("Năm sinh của bạn là: " + year);
    }
}