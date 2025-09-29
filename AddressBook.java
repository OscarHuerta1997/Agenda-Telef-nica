import java.io.*;
import java.util.ArrayList;

public class AddressBook {
    private ArrayList<String> contacts;
    private String filename;

    public AddressBook(String filename) {
        this.filename = filename;
        this.contacts = new ArrayList<>();
    }

    public void load() {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                contacts.add(line);
            }
            System.out.println("Contactos cargados correctamente.");
        } catch (IOException e) {
            System.out.println("No se encontraron contactos guardados, favor de crear uno nuevo.");
        }
    }

    private void save() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (String contact : contacts) {
                bw.write(contact);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar contactos: " + e.getMessage());
        }
    }

    public void list() {
        if (contacts.isEmpty()) {
            System.out.println("No hay contactos registrados.");
        } else {
            System.out.println(" Lista de contactos");
            for (String contact : contacts) {
                System.out.println(contact);
            }
        }
    }

    public void add(String name, String phone) {
        String contact = name + " - " + phone;
        contacts.add(contact);
        save();
        System.out.println("Conta1cto agregado correctamente.");
    }

    public void remove(String name) {
        boolean removed = contacts.removeIf(c -> c.startsWith(name + " -"));
        if (removed) {
            save();
            System.out.println("Contacto eliminado.");
        } else {
            System.out.println("No se encontró el contacto.");
        }
    }
}
