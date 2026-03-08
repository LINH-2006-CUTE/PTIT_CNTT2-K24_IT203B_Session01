package btvn.bai5;

import java.util.Scanner;

public class User {
    private int age;

    public void setAge(int age) {
        if (age < 0) {
            throw new InvalidAgeException("Lỗi: Tuổi không thể âm!");
        }
        this.age = age;
        System.out.println("Tuổi" + age);
    }

    public int getAge() {
        return age;
    }
}