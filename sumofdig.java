import java.util.Scanner;

public class sumofdig {
    public static void main(String[] args) {
        
        int x;
        System.out.println("Enter a positive integer:");

        Scanner sc = new Scanner(System.in);

        x  = sc.nextInt();
        int y = 0;
        int rem = 0;


        while (x!= 0) {
            rem = x %10;
            x = x/10;
            y = y + rem;
        }

        System.out.println(y);

    }
}
