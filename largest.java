import java.util.Scanner;

public class largest {
    public static void main(String[] args) {
        
        System.out.println("Enter 3 positive integers:");

        int x, y, z;
        Scanner sc = new Scanner(System.in);

        x = sc.nextInt();
        y = sc.nextInt();
        z = sc.nextInt();

        // if (x>y>z)
        // {
        //     System.out.println(x + " is greatest.");
        // }

        // else if (y>{
        //     System.out.println(x + " is greatest.")
        // }

        if (x>y) {

            if (x>z){
                System.out.println(x + " is greatest.");
            }
            else{
                System.out.println(z + " is greatest.");
            }
        }
        else if (y > z) {

            if (y>x){
                System.out.println(y + " is greatest.");
            }
            else {
                System.out.println(x + " is greatest.");
            }
        }
        else if (x == y) {

            if (y == z){
            System.out.println("All are equal.");
            }
        }
        else {
            System.out.println(z + " is greatest.");
        }




    }
}
