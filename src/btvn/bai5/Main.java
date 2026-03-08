package btvn.bai5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        User newUser = new User();

        try {
            System.out.println("đang chạy");
            newUser.setAge(30);
            System.out.printf("======================================\n");
            newUser.setAge(-1000000); // ném InvalidAgeException
            System.out.println("không thấy ngoại lệ được ném ra");

        } catch (InvalidAgeException e) {
            System.out.println("lỗi: " + e.getMessage());
        }

    }
}
