//Elijah Johnson

import java.util.Scanner;

public class Main {

    //1 parameter
    public static void multiUse(int a) {
        System.out.println("Numbers from 1 to " + a + ":");

        for (int i = 1; i <= a; i++) {
            System.out.print(i + " ");
        }

        System.out.println();
    }

    //2 parameters
    public static void multiUse(int a, int b) {
        double average = (a + b) / 2.0;

        System.out.println("Average = " + average);
    }

    //3 parameters
    public static void multiUse(int a, int b, int c) {
        int max = a;

        if (b > max) {
            max = b;
        }

        if (c > max) {
            max = c;
        }

        System.out.println("Maximum = " + max);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // One parameter
        System.out.print("Enter one number: ");
        int num1 = input.nextInt();
        multiUse(num1);

        // Two parameters
        System.out.print("\nEnter two numbers: ");
        int x = input.nextInt();
        int y = input.nextInt();
        multiUse(x, y);

        // Three parameters
        System.out.print("\nEnter three numbers: ");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        multiUse(a, b, c);

        input.close();
    }
}