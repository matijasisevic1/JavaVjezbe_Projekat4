import java.util.Scanner;

public class CijenaProizvoda {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double cijena = 0;
        boolean ispravno = false;

        while (!ispravno) {
            System.out.print("Unesite cijenu proizvoda: ");
            String unos = scanner.nextLine();

            try {
                cijena = Double.parseDouble(unos);

                if (cijena <= 0) {
                    throw new IllegalArgumentException("Cijena mora biti pozitivan broj!");
                }

                ispravno = true;

            } catch (NumberFormatException e) {
                System.out.println("Greška: morate unijeti broj, a ne tekst!");
            } catch (IllegalArgumentException e) {
                System.out.println("Greška: " + e.getMessage());
            }
        }

        System.out.println("Uspješno ste unijeli cijenu proizvoda: " + cijena);
        scanner.close();
    }
}
