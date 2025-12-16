import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Java Toolkit MVP!");
        System.out.print("Enter your name: ");

        String name = scanner.nextLine();
        System.out.println("Hello, " + name + "! This is your Java CLI MVP.");

        scanner.close();
    }
}