package btvn.bai3;

public class User {
    private int age;
    private String name;

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Tuổi không thể âm!");
        }
        this.age = age;
        System.out.println("Tuổi : " + age);
    }


    public static void main(String[] args) {
        User user1 = new User();

        try {
            user1.setAge(18);
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi" + e.getMessage());
        }

        try {
            user1.setAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi" + e.getMessage());
        }

    }
}
