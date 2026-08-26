import java.util.Scanner;

public class secondlargest {
    
    public static void main(String[] args) {
        
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. of element:");
        n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the Element of array:");
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int largest = arr[0];
        
        int smallest = 0;
    

        for (int i = 0; i < n; i++){
            
            if (arr[i] > largest){
                largest = arr[i];
            }
            if(arr[i] < smallest){
                smallest = arr[i];
            }
        }
        
        System.out.println(largest);
        System.out.println(smallest);

        int secondlarge = smallest;
        for (int i = 0; i < n; i++){
                    if (arr[i] > secondlarge && arr[i]!= largest){
                secondlarge = arr[i];
            }
        }

        System.out.println(secondlarge + " is the second largest element in the array.");




    }
}
