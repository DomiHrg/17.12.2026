import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String ulaz = sc.nextLine();

        String[] rijeci = ulaz.split(" ");
        {
            for (int i = rijeci.length - 1; i >= 0; i--) {

                System.out.print(rijeci[i] + " ");
            }
        }
    }
}
