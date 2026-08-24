// used both at bottom but nvm

import java.util.Scanner;

public class decioct {
    
    public static int decimaltoAnybase(int n, int b) {
        
        int num =0;
        int i = 1;

        while(n!= 0 ){
            int rem = n%b;
            n = n/b;
            num = num + rem * i;
            i = i*10;
        }
        return num;

    }

    public static int anybaseToDecimal(int n, int b){

        int ans = 0;
        int i = 1;
        while (n!= 0){
            int rem = n%10;
            n = n/10;
            ans = ans + rem*i;
            i = i*b;


        }

        return ans;
    }

    public static int anybaseToAnybase(int n, int b){
        int ans = 0;
        int mid = anybaseToDecimal(ans, b)



        return ans;
    }
        public static void main(String[] args) {

            int n, b;
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the number you want to convert:");
            n = sc.nextInt();
            System.out.println("Enter the base:");
            b = sc.nextInt();

            System.out.println(decimaltoAnybase(n, b));
            System.out.println(anybaseToDecimal(n, b));
            
        }
}
