import java.util.Scanner;

public class Main {

    public static void reverse(double[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            double temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements ");
        int n = sc.nextInt();

        double[] arr = new double[n];

        System.out.println("Enter the elements");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextDouble();
        }

        reverse(arr);

        System.out.println("Reversed array:");
            for (int i = 0; i < arr.length; i++) {
                    System.out.print(arr[i] + " ");

        }
    }
}
