import java.util.Random;
import java.util.Scanner;

public class bubbleSort2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Input the length of n");
        int size = sc.nextInt();

        int arr[] = new int [size];

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(50);
        }

        System.out.println("Unsorted Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }


        int sizeArr = arr.length;
        int temp = 0;

        for (int i = 0; i < sizeArr - 1; i++) {
            for (int j = 0; j < sizeArr - i - 1; j++){
                if (arr[j] > arr[j+  1]){
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println();
        System.out.println("Sorted Array:");
        for(int num : arr){
            System.out.print(num + " ");
        }

        double median;
        int n = arr.length;

        if (n % 2 == 1) {
            median = arr[n / 2];
        }
        else {
            median = Math.floor((arr[n / 2 - 1] + arr[n / 2]) / 2.0);
        }

        System.out.println();
        System.out.println("Median: " + (int) median);
    }
}