import java.util.Scanner;

public class Niz_Brojeva {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("unesite duzinu niza");
        int d =sc.nextInt();

        System.out.println("unesite "+d+" polja");
        int min=sc.nextInt();
        int max=min;

        for (int i = 1 ; i<d ; i++){
            int broj=sc.nextInt();
            min=Math.min(min,broj);
            max=Math.max(max,broj);
        }
        System.out.println("najmanji broje u nizu je "+min);
        System.out.println("najveci broje u nizu je "+max);



    }

}