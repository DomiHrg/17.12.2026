import java.util.Scanner;

public class Zadatak_OIB {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.println("Unesite vaš oib: ");

        String oib = sc.nextLine();

        if (oib.length() != 11) {
            System.out.println("OIB mora imati 11 znamenki!");
            return;
        }

        int ostatak = 10;


        for (int i = 0; i < 10; i++) {

            int znamenke = oib.charAt(i) - '0';


            ostatak = (znamenke + ostatak) % 10;
            if (ostatak == 0) {
                ostatak = 10;
            }

            ostatak = (ostatak * 2) % 11;

        }

            int kontrolna = 11 - ostatak;
            if (kontrolna == 10) {
                kontrolna = 0;
            }
            int zadnjaZnamenka = oib.charAt(10) - '0';

            if (kontrolna == zadnjaZnamenka) {

                System.out.println("Oib je ispravan");
            } else {
                System.out.println("oib je ne ispravan");
            }

    }
}
