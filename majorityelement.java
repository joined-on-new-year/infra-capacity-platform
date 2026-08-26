import java.util.Scanner;

public class majorityelement {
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


        int val = arr[0];
        int count = 0;

        for (int  i = 0; i < n; i++){
            if (val == arr[i]){
                count++;
            }
            else{
                count--;
            }
            if (count == 0){
                val = arr[i];
            }

        }
            int temp = 0;
        for (int i = 0; i< n; i++){
            if(arr[i] == val){
                temp++;
            }
        }

        if (temp > arr.length/2){
            System.out.println(val + " is the majority element.");
        }


    }
}
