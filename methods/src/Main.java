import java.util.Scanner;

public class Main {

    public static void square(int number) {
        double result = Math.pow(number, 2);
        System.out.println("Square of your entered number is: " + result);
    }

    public static double cylinderVolume (double radius, double height) {
        return Math.PI * radius * radius * height;
    }

    public static int sumArray (int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    public static String reversedString (String text) {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }
        return reversed;
    }

    public static int power (int a, int b) {
        int result = 1;
        for (int i = 0; i < b; b++) {
            result *= a;
        }
        return result;
    }

    public static void printTextNTimes (int n, String text) {
        for (int i = 0; i < n; i++) {
            System.out.println(text);
        }
    }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an integer:");
        int number = sc.nextInt();
        square(number);
        //------------------------------------------------
        System.out.println("Enter radius:");
        double radius = sc.nextDouble();

        System.out.println("Enter height:");
        double height = sc.nextDouble();

        double volume = cylinderVolume(radius, height);
        System.out.printf("Cylinder volume: %.2f\n", volume);
        //------------------------------------------------
        System.out.println("How many numbers in array?");
        int size = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter numbers:");

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = sumArray(arr);
        System.out.println("Sum of array: " + sum);
        //------------------------------------------------
        sc.nextLine();
        System.out.println("Enter a text:");
        String text = sc.nextLine();

        String reversed = reversedString(text);
        System.out.println("Reversed text: " + reversed);
        //------------------------------------------------
        System.out.println("Enter base (a):");
        int a = sc.nextInt();

        System.out.println("Enter exponent (b):");
        int b = sc.nextInt();

        int powerResult = power(a, b);
        System.out.println("Result of a^b: " + powerResult);
        //------------------------------------------------
        sc.nextLine();
        System.out.println("Enter text to print:");
        String repeatText = sc.nextLine();

        System.out.println("How many times?");
        int times = sc.nextInt();

        printTextNTimes(times, repeatText);

        sc.close();


    }

}