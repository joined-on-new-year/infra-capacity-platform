import java.util.Scanner;

public class sumofsubarray {


            
public static int sumofdig (int[] arr){

     int sum = 0;
     int start = 0;
     int end = 0;
     int n = arr.length;
        for (int i = 0; i < n; i++){
            
            int temp =0;
            for (int j = 0; j+i<n; j++){
                temp = arr[j+i] + temp;
                            if(temp > sum){
                sum = temp;
                start = i;
                end = j+i;
            }
            
            }
        }

        System.out.println("The subarray with maximum sum is:");

        for(int i =start; i<= end; i++){
            System.out.print(arr[i] + " ");
        }
        System.err.println();

        return sum;
        }
    public static void main(String[] args) {
        
        int n; 
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. of element is array:");
        n = sc.nextInt();

        int[] arr = new int[n];
System.out.println("Enter the elements of array:");
        for (int i = 0; i <n; i++){
            arr[i] = sc.nextInt();
        }


        System.out.println("The sum is: " + sumofdig(arr));

    }
}
