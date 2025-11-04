package Calculatrice1;
public class Main {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        // Call the static method using the class name
        System.out.println("a * b =" + Operation.multiplication(a, b));
	System.out.println("a - b =" + Operation.soustraction(a, b));
	System.out.println("a * b =" + Operation.addition(a, b));
    }
}

