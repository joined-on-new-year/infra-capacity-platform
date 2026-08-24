import java.util.Scanner;

public class maxminarr {
    
        public static void main(String[] args) {

            int n;
            System.out.println("Enter the no. of elements in array:");
            Scanner sc = new Scanner(System.in);
            n = sc.nextInt();
            int [] arr = new int[n];
            System.out.println("Enter the elements of array:");

            for (int a = 0; a < n; a++) {
                arr[a] = sc.nextInt();
            }
            int max = arr[0];
            int min = arr[0];
            
            for (int i = 0; i < n; i++) {

                if (arr[i] > max) {
                    max = arr[i];
                    // System.out.println(arr[i]);

                }

                 if (arr[i] < min) {
                    min = arr[i];
                    // System.out.println(arr[i]);

                }
            }
            System.out.println(max + " is the greatest number.");

            System.out.println(min + " is the smallest number");

        }

}
