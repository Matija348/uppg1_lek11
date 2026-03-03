import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class PersonRegister {

    public static void main(String[] args) {

        ArrayList<Person> register = new ArrayList<>();

        // 1. Lägg till startpersoner
        register.add(new Person("Anna", 1990));
        register.add(new Person("Bertil", 1955));
        register.add(new Person("Carl", 2005));
        register.add(new Person("David", 1982));

        Scanner scanner = new Scanner(System.in);
        int val;

        do {
            System.out.println("\n--- PERSONREGISTER ---");
            System.out.println("1. Lägg till person");
            System.out.println("2. Söka person");
            System.out.println("3. Ta bort person");
            System.out.println("4. Visa alla");
            System.out.println("5. Sortera");
            System.out.println("0. Avsluta");
            System.out.print("Välj: ");

            val = scanner.nextInt();
            scanner.nextLine(); // rensa rad

            switch (val) {

                case 1:
                    System.out.print("Namn: ");
                    String namn = scanner.nextLine();

                    System.out.print("Födelseår: ");
                    int ar = scanner.nextInt();
                    scanner.nextLine();

                    register.add(new Person(namn, ar));
                    System.out.println("Person tillagd!");
                    break;

                case 2:
                    System.out.print("Ange namn att söka: ");
                    String sokNamn = scanner.nextLine();

                    boolean hittad = false;
                    for (Person p : register) {
                        if (p.getNamn().equalsIgnoreCase(sokNamn)) {
                            System.out.println("Hittad: " + p);
                            hittad = true;
                        }
                    }

                    if (!hittad) {
                        System.out.println("Personen hittades inte.");
                    }
                    break;

                case 3:
                    System.out.print("Ange namn att ta bort: ");
                    String taBortNamn = scanner.nextLine();

                    register.removeIf(p -> p.getNamn().equalsIgnoreCase(taBortNamn));
                    System.out.println("Om personen fanns är den nu borttagen.");
                    break;

                case 4:
                    System.out.println("\nAlla personer:");
                    for (Person p : register) {
                        System.out.println(p);
                    }
                    break;

                case 5:
                    Collections.sort(register);
                    System.out.println("Listan är nu sorterad efter namn.");
                    break;

                case 0:
                    System.out.println("Programmet avslutas.");
                    break;

                default:
                    System.out.println("Ogiltigt val!");
            }

        } while (val != 0);

        scanner.close();
    }
}
