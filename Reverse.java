import java.util.Scanner;


public class Reverse{

    public static void main (String[] args){

        int i;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a positive Integer:");

        i = sc.nextInt();
    

        // while (i>0){
        //     int dig = i%10;
        //     i = i/10;
        //     System.out.print(dig);
        // }
        int rev = 0;


        while(i>0){
            
            int rem = i%10;
            i = i/10;
            rev = rev*10 + rem;
        }

        System.out.println(rev);



    }

}