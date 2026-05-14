package URI_Online_Judge;

import java.util.Locale;
import java.util.Scanner;

public class URI1007 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int A, B, C, D, DIF;

        A = sc.nextInt();
        B = sc.nextInt();
        C = sc.nextInt();
        D = sc.nextInt();

        DIF = (A * B - C * D);

        System.out.println("DIFERENCA = " + DIF);

        sc.close();
    }
    
}
