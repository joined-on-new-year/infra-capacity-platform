import java.util.Scanner;

public class dataAtPartIndex {

    public static void main(String[] args) {
        
        int n;
        
        Scanner  sc = new Scanner(System.in);
        System.out.println("Enter the number of elements");
        n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

        }

        int x;
        System.out.println("Which place element you want:");
        x = sc.nextInt();
        System.out.println(arr[x-1]);

        int y;
        System.out.println("Which elements place you want:");
        y = sc.nextInt();
        boolean found = false;

        for (int i =0; i < n; i++){
            if (arr[i] == y){
                System.out.println(i+1);
                found = true;
            }
            }
            
            if (found == false) {
                     
                
                System.out.println("The specified no. is not in array. ");
            }
        }


               
                
    }
    

