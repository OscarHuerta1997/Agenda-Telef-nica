import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AddressBook agenda = new AddressBook("contactos.txt");

        agenda.load();

        int option;
        do {
            System.out.println("\n===== AGENDA TELEFÓNICA =====");
            System.out.println("1. Lista de contactos");
            System.out.println("2. Crear contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    agenda.list();
                    break;
                case 2:
                    System.out.print("Nombre: ");
                    String name = sc.nextLine();
                    System.out.print("Teléfono: ");
                    String phone = sc.nextLine();
                    agenda.add(name, phone);
                    break;
                case 3:
                    System.out.print("Nombre del contacto a eliminar: ");
                    String deleteName = sc.nextLine();
                    agenda.remove(deleteName);
                    break;
                case 4:
                    System.out.println("Saliendo... Los contactos quedan guardados en contactos.txt");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while (option != 4);

        sc.close();
    }
}
