import java.util.Scanner;


public class palindrome{

        public static void main(String[] args) {
            
            int x;
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter a positive Integer:");
            x = sc.nextInt();

            int rem;
            int n = 0;
            int p = x;
            int count = 0;

            while(p!= 0) {
                rem = p%10;
                p = p/10;
                n = rem + n*10;
                count++;
            }

            // System.out.println(n);
                int a, b;
                int c = 0;
                int org = x;

            for (int i = 0; i < count; i++){
                a = x%10;
                x = x/10;
                b = n%10;
                n = n/10;
                if (a == b){
                    c++;
                }
            }
            if (c == count) {
                System.out.println(org + " is a palindrome");
            }
            else {
                System.out.println(org + " is not a palindrome");
            }
          
        }

    }