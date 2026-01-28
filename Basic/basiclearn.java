package Basic;

import java.util.Scanner;

public class basiclearn {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        int id;
        String name;
        int age;
        String gender, address;

        System.out.print("Enter your ID      :");
        id = scan.nextInt();
        scan.nextLine(); // 🔥 consume newline

        System.out.print("Enter your Name    :");
        name = scan.nextLine();

        System.out.print("Enter your Age     :");
        age = scan.nextInt();
        scan.nextLine(); // 🔥 consume newline

        System.out.print("Enter your Gender  :");
        gender = scan.nextLine();

        System.out.print("Enter your Address :");
        address = scan.nextLine();

        System.out.println("\n--- OUTPUT ---");
        System.out.println("ID      : " + id);
        System.out.println("NAME    : " + name);
        System.out.println("AGE     : " + age);
        System.out.println("GENDER  : " + gender);
        System.out.println("ADDRESS : " + address);

        scan.close();        
    }
}
