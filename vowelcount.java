import java.util.Scanner;

public class vowelcount {

    public static int vowel(String w){

        int ans = 0;
        int n = w.length();


        for (int i = 0; i < n; i++){
            if (w.charAt(i) == 'a' ||w.charAt(i) == 'e' || w.charAt(i) == 'i' ||w.charAt(i) == 'o' ||w.charAt(i) == 'u' ){
                ans++;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        String w;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the word:");
        w = sc.next();
        System.out.println(vowel(w));

    }
    
}
