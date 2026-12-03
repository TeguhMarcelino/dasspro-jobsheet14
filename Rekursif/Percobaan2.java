package Rekursif;
import java.util.Scanner;
public class Percobaan2 {
    static int hitungPangkat(int x, int y) {
        if (y==0) {
            return (1);
        } else {
            return (x* hitungPangkat(x, y-1));
        }
    }
    static void print(int x, int y) {
        System.out.print(x);
        for (int i = 0; i<y-1; i++) {
            System.out.print("x"+x);
        }
        System.out.print("x1 = ");

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bilangan, pangkat;
        System.out.print("Bilangan yang dihitung: ");
        bilangan =  sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();
        print(bilangan, pangkat);
        System.out.println(hitungPangkat(bilangan, pangkat));

    }
}
