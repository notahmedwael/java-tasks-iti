package manager;

import model.Client;
import services.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class ClientManager {
    private final List<Client> clients;

    public ClientManager(List<Client> clients) {
        this.clients = clients;
    }

    public Client getClientById(int id) throws IllegalArgumentException {
        return clients.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Client not found."));
    }

    public void manageClients() {
        int choice;
        do {
            System.out.println("\n--- CLIENT MENU ---");
            System.out.println("1. Add Client");
            System.out.println("2. View Client");
            System.out.println("3. Update Client");
            System.out.println("4. Delete Client");
            System.out.println("5. Display All Clients");
            System.out.println("0. Back");
            choice = InputValidator.readInt("Choose: ");
            switch (choice) {
                case 1 -> addClient();
                case 2 -> viewClient();
                case 3 -> updateClient();
                case 4 -> deleteClient();
                case 5 -> displayAllClients();
            }
        } while (choice != 0);
    }

    private void addClient() {
        try {
            int id = InputValidator.readInt("ID: ");
            if (clients.stream().anyMatch(c -> c.getId() == id)) {
                System.out.println("❌ ID already exists.");
                return;
            }

            String name = InputValidator.readString("Name: ");
            String email = InputValidator.readEmail("Email: ");
            if (clients.stream().anyMatch(c -> c.getEmail().equalsIgnoreCase(email))) {
                System.out.println("❌ Email already exists.");
                return;
            }

            clients.add(new Client(id, name, email));
            System.out.println("Client added successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private void viewClient() {
        int id = InputValidator.readInt("Client ID: ");
        clients.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .ifPresentOrElse(
                        c -> System.out.println(c.getClientDetails()),
                        () -> System.out.println("Client not found.")
                );
    }

    private void updateClient() {
        int id = InputValidator.readInt("Client ID: ");
        clients.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .ifPresentOrElse(c -> {
                    String name = InputValidator.readString("New Name: ");
                    String email = InputValidator.readEmail("New Email: ");
                    if (clients.stream().anyMatch(other -> other.getEmail().equalsIgnoreCase(email) && other.getId() != id)) {
                        System.out.println("❌ Email already exists.");
                        return;
                    }
                    c.setName(name);
                    c.setEmail(email);
                    System.out.println("Updated successfully!");
                }, () -> System.out.println("Client not found."));
    }

    private void deleteClient() {
        int id = InputValidator.readInt("Client ID: ");
        clients.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .ifPresentOrElse(c -> {
                    clients.remove(c);
                    System.out.println("Deleted successfully!");
                }, () -> System.out.println("Client not found."));
    }

    private void displayAllClients() {
        if (clients.isEmpty()) {
            System.out.println("No clients available.");
            return;
        }
        clients.forEach(c -> System.out.println(c.getClientDetails()));
    }
}
