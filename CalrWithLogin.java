import java.util.Scanner;
public class CalrWithLogin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correctUsername = "Harsha";
        String correctPassword = "1234";
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        if (username.equals(correctUsername) && password.equals(correctPassword)) {
            System.out.println("Login successful! Welcome " + username);
            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();
            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();
            System.out.print("Enter operation (+, -, *, /): ");
            char a = sc.next().charAt(0);
            double result = 0;
            if (a == '+') {
                result = num1 + num2;
            } else if (a == '-') {
                result = num1 - num2;
            } else if (a == '*') {
                result = num1 * num2;
            } else if (a == '/') {
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Cannot divide by zero!");
                    sc.close();
                    return;
                }
            } else {
                System.out.println("Invalid operation!");
                sc.close();
                return;
            }

            System.out.println("Result: " + result);
        } else {
            System.out.println("Login failed! Invalid username or password.");
        }

        sc.close();
    }
}
