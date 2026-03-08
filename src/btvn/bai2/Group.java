package btvn.bai2;

import java.util.Scanner;

public class Group {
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

        public static void calculateGroupSize(String totalPeopleMessage, String numberOfGroupsMessage) {
            int totalPeople = 0;
            int numberOfGroups = 0;
            while (true) {
                System.out.print(totalPeopleMessage);
                try {
                    String rawInput = sc.nextLine();
                    totalPeople = Integer.parseInt(rawInput);
                    if (totalPeople < 0) {
                        System.out.println(RED + " Lỗi: Tổng số người không thể âm" + RESET);
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println(RED + "Lỗi: Phải nhập số nguyên cho tổng số người!!!" + RESET);
                }
            }

            while (true) {
                System.out.print(numberOfGroupsMessage);
                try {
                    String rawInput = sc.nextLine();
                    numberOfGroups = Integer.parseInt(rawInput);
                    try {
                        int group = totalPeople / numberOfGroups;
                        System.out.println(GREEN + "Chia thành công!" + RESET);
                        System.out.println("Mỗi nhóm có: " + group + " người.");
                        break;
                    } catch (ArithmeticException e) {
                        System.out.println(RED + "Không thể chia cho 0!" + RESET);
                    }

                } catch (NumberFormatException e) {
                    System.out.println(RED + "Lỗi: Phải nhập số nguyên cho số nhóm!!!" + RESET);
                }
            }
        }

        public static void main(String[] args) {
             int year = getYearOfBirth("Mời bạn nhập năm sinh: ");
             System.out.println("Năm sinh của bạn là: " + year);
            calculateGroupSize("Nhập tổng số người: ", "Nhập số nhóm muốn chia: ");

        }
    }