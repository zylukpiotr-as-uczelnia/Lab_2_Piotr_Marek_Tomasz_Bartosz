package piotr;

public class Calculator {

    public static void main(String[] args) {
        System.out.println("Suma = " + sum(1, 2));
        System.out.println("Suma odejmowania = " + subtract(3, 7));
    }

    public static int sum(int number, int secondNumber) {
        return number + secondNumber;
    }

    public static int subtract(int number, int secondNumber) {
        return number - secondNumber;
    }
}
