import java.util.Scanner;

public class sumofcircularsubarray {

    public static int Kadanes(int[] arr){
                int cs = arr[0];
        int os = arr[0];
        for (int i = 0; i < arr.length; i++){

            if (arr[i] > cs + arr[i]){
                cs = arr[i];
            }
            else {
                cs = cs + arr[i];
            }
            os = Math.max(os, cs);
        }
        return os;
    }

    public static void main(String[] args) {
        
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. of elements in array:");
        n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements of array:");

        for (int i = 0; i < n; i++){
            arr[i]  = sc.nextInt();
        }
        
        int Linearsum = Kadanes(arr);

        int ts = 0;
        for (int i = 0;  i < n ; i++){
            ts = ts + arr[i];
            arr[i] = -1*arr[i];
        }

        int Invertedsum  = Kadanes(arr);
        int Maxsum = 0;
        if (ts + Invertedsum == 0) {
            Maxsum = Linearsum;
        }
        else{
            Maxsum = ts + Invertedsum;
        }

            System.out.println(Maxsum);

        

    }

    
}
 

