package ex7_3;

import java.util.Scanner;

    public class main {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Tạo dối tượng thứ 1
            Person person = new Person();
            System.out.println("Nhập tên người thứ 1 :");
            person.setName(scanner.nextLine());
            System.out.println("Nhập tuổi người thứ 1 :");
            person.setAge(scanner.nextInt());
            scanner.nextLine();  // Đọc dòng trống

            // Tạo dối tượng thứ 2
            Person person2 = new Person();
            System.out.println("Nhập tên người thứ 2 :");
            person2.setName(scanner.nextLine());
            System.out.println("Nhập tuổi người thứ 2 :");
            person2.setAge(scanner.nextInt());

            // So sanh tuoi
            if (person.getAge() > person2.getAge()) {
                System.out.println(person.getName() + "lớn tuổi hơn " + person2.getName());
            } else if (person.getAge() < person2.getAge()) {
                System.out.println(person.getName() + "nhỏ tuổi hơn " + person2.getName());

            } else {
                System.out.println(" Hai người bằng tuổi nhau");
            }
        }

    }

