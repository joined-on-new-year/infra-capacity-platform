import java.util.Scanner;


public class Reverse{

        public static void main(String[] args) {
            
            int x;
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter a positive Integer:");
            x = sc.nextInt();

            int rem;
            int n = 0;

            while(x!= 0) {
                rem = x%10;
                x = x/10;
                n = rem + n*10;
            }

            System.out.println(n);
        }

    }