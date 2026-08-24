import java.util.Scanner;

public class frequency {
    
    public static void main(String[] args) {
        
        int x, y;
        Scanner sc  = new Scanner(System.in);

        System.out.println("Enter the number:");
        x = sc.nextInt();
        System.out.println("Enter the digit whose frequency you want:");
        y = sc.nextInt();

        int rem = 0;
        int count = 0;

        while (x!= 0){
            rem = x%10;
            x = x/10;

            if (rem == y){
                count++;
            }
        }
        System.out.println(y + " has a frequency of " + count);

    }

}
