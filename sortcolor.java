import java.util.Scanner;

public class sortcolor {
    public static void main(String[] args) {
        
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements:");
        n = sc.nextInt();

        int[] arr = new int[n];
        for(int i =0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int i = 0, j= 0, k = n;
        while(i < k){
            if (arr[i] == 0){
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                i++;
                j++;

            }
            else if (arr[i] == 2){
                int temp = arr[k-1];
                arr[k-1] = arr[i];
                arr[i] = temp;
                k--;
            }
            else {
                i++;
            }


        }
            for (int l = 0; l<n; l++){
                System.out.println(arr[l]);
            }
    }
}
