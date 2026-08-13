import java.util.Scanner;

public class Inverse{

    public static void main(String[] args) {
        

        int n;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        n = sc.nextInt();

          int inv = 0;
          int op = 1;

          while (n!= 0){
            int od = n%10;
            int id = op;
            int ip = od;

            inv = inv + id * (int)Math.powExact(10, ip-1);
            n = n/10;
            op++;
          }

          System.out.println("Inverse of the number is: " + inv );

    }
}