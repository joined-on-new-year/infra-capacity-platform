import java.util.Scanner;

public class kadanesalgo {
    
    public static int submaxsum(int[] arr){
        int sum = arr[0];
        int os = arr[0];
        for(int i = 0; i<arr.length; i++){

            if(arr[i] + sum > arr[i]){
                sum = sum + arr[i];
            }
            else{
                sum = arr[i];
            }
            os = Math.max(os, sum);
        }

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

        System.out.println(submaxsum(arr));

    }
}