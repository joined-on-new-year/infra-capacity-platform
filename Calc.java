import java.util.Scanner;



public class Calc {

public static void main(String[] args) {

    int x,y;
    Scanner in = new Scanner(System.in);
    System.out.println("What is the first no.?");
    x = in.nextInt();

    System.out.println("What is the Second no.?");
    y = in.nextInt();

    // int z = x+y;
    System.out.println("Total:" + (x+y));
  }  
    
}
