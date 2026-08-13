import java.util.Scanner;

public class prime {
     public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int i;
        System.out.println("Enter a Natural number: ");
        i = sc.nextInt();
        int count = 0;

        int root =(int)Math.sqrt(i);
        System.err.println(root);


    if (i > 0){
        for (int j = 1; j*j<= i; j++){

            if (i%j == 0){
                if (j*j == i){
                    count++;
                }
                else{
                count+=2;
                }
            }

        }

        if (count > 2){
            
            System.out.println(i + " is not prime.");
        }
        else if (count < 2){
            System.out.println(i + " is neither prime not composite.");
        }
        else {
            System.out.println(i+ " is prime.");
     }

    } else {
        System.out.println("Please enter a positive integer.");
    }
        
}
}
