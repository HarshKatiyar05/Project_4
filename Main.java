

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ScientificCalculator calculator = new ScientificCalculator();

        while (true) {

            System.out.println("\n===============================");
            System.out.println("     SCIENTIFIC CALCULATOR");
            System.out.println("===============================");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Modulus");
            System.out.println("6. Power");
            System.out.println("7. Square Root");
            System.out.println("8. Square");
            System.out.println("9. Reciprocal");
            System.out.println("10. Factorial");
            System.out.println("11. Absolute Value");
            System.out.println("12. Sine");
            System.out.println("13. Cosine");
            System.out.println("14. Tangent");
            System.out.println("15. Log Base 10");
            System.out.println("16. Natural Log");
            System.out.println("17. Exit");

            System.out.print("\nChoose Option: ");

            int choice = sc.nextInt();

            if (choice == 17) {
                System.out.println("Thank you for using Scientific Calculator.");
                break;
            }

            double num1, num2;

            switch (choice) {

                case 1:
                    System.out.print("Enter First Number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter Second Number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Result = " + calculator.add(num1, num2));
                    break;

                case 2:
                    System.out.print("Enter First Number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter Second Number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Result = " + calculator.subtract(num1, num2));
                    break;

                case 3:
                    System.out.print("Enter First Number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter Second Number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Result = " + calculator.multiply(num1, num2));
                    break;

                case 4:
                    System.out.print("Enter First Number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter Second Number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Result = " + calculator.divide(num1, num2));
                    break;

                case 5:
                    System.out.print("Enter First Number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter Second Number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Result = " + calculator.modulus(num1, num2));
                    break;

                case 6:
                    System.out.print("Enter Base: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter Exponent: ");
                    num2 = sc.nextDouble();
                    System.out.println("Result = " + calculator.power(num1, num2));
                    break;

                case 7:
                    System.out.print("Enter Number: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result = " + calculator.squareRoot(num1));
                    break;

                case 8:
                    System.out.print("Enter Number: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result = " + calculator.square(num1));
                    break;

                case 9:
                    System.out.print("Enter Number: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result = " + calculator.reciprocal(num1));
                    break;

                case 10:
                    System.out.print("Enter Integer: ");
                    int n = sc.nextInt();
                    System.out.println("Result = " + calculator.factorial(n));
                    break;

                case 11:
                    System.out.print("Enter Number: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result = " + calculator.absolute(num1));
                    break;

                case 12:
                    System.out.print("Enter Angle (Degrees): ");
                    num1 = sc.nextDouble();
                    System.out.println("Result = " + calculator.sine(num1));
                    break;

                case 13:
                    System.out.print("Enter Angle (Degrees): ");
                    num1 = sc.nextDouble();
                    System.out.println("Result = " + calculator.cosine(num1));
                    break;

                case 14:
                    System.out.print("Enter Angle (Degrees): ");
                    num1 = sc.nextDouble();
                    System.out.println("Result = " + calculator.tangent(num1));
                    break;

                case 15:
                    System.out.print("Enter Number: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result = " + calculator.log10(num1));
                    break;

                case 16:
                    System.out.print("Enter Number: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result = " + calculator.naturalLog(num1));
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }
        }

        sc.close();
    }
}
class ScientificCalculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0)
            return Double.NaN;
        return a / b;
    }

    public double modulus(double a, double b) {
        return a % b;
    }

    public double power(double a, double b) {
        return Math.pow(a, b);
    }

    public double squareRoot(double a) {
        return Math.sqrt(a);
    }

    public double square(double a) {
        return a * a;
    }

    public double reciprocal(double a) {
        return 1 / a;
    }

    public long factorial(int n) {

        if (n < 0)
            return -1;

        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }

    public double absolute(double a) {
        return Math.abs(a);
    }

    public double sine(double degree) {
        return Math.sin(Math.toRadians(degree));
    }

    public double cosine(double degree) {
        return Math.cos(Math.toRadians(degree));
    }

    public double tangent(double degree) {
        return Math.tan(Math.toRadians(degree));
    }

    public double log10(double a) {
        return Math.log10(a);
    }

    public double naturalLog(double a) {
        return Math.log(a);
    }
}
