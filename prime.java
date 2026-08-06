import java.util.Scanner;

public class prime {
     public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int i;
        System.out.println("Enter a Natural number: ");
        i = sc.nextInt();

        for (int j = 1; j<= i; j++){

            if (i%j == 0){
                System.out.println(i + " is not prime.");
            
            
            } else{
                System.out.println(i + " is prime.");
                
            }

        }



     }
}
