package service;
import model.Products;
import model.ProduitElectronic;
import model.Clients;
import java.util.*;

public class GestionProduct {

    public static List<Products> addProduct(List<Products> products) {
        Scanner input = new Scanner(System.in);

        System.out.print("Entrez le nom du produit: ");
        String productName = input.nextLine();

        System.out.print("Entrer le prix du produit: ");
        double productPrice = input.nextDouble();

        System.out.print("Entrez le stock du produit: ");
        int productStock = input.nextInt();
        input.nextLine();
        System.out.println("Est ce qu'il s'agit d'un produit électronique? (yes/no): ");
        String isElectronic = input.nextLine();
        
        if (isElectronic.equals("yes")) {
            System.out.print("Entrez la durée de garantie en mois: ");
            int guarantee = input.nextInt();
            input.nextLine();
            ProduitElectronic electronicProduct = new ProduitElectronic(productName, productPrice, productStock, guarantee);
            products.add(electronicProduct);
        } else {
            Products product = new Products(productName, productPrice, productStock);
            products.add(product);
        }
            
        System.out.println("Produit ajouté avec succès!");
        return products;
    }

    public static void displayProducts(List<Products> products) {
        if (products.isEmpty()) {
            System.out.println("Aucun produit disponible.");
        } else {
            System.out.println("\n=== Liste des produits ===");
            for (int i = 0; i < products.size(); i++) {
                Products product = products.get(i);
                System.out.println(i + 1 + ". " + product.getName() + " - $" + product.getPrice() + " - Stock: " + product.getStock());
                if (product instanceof ProduitElectronic) {
                    System.out.println("   Garantie: " + ((ProduitElectronic) product).getGuarantee() + " mois");
                }
            }
        }
    }

    public static List<Products> updateProduct(List<Products> products) {
        Scanner input = new Scanner(System.in);
        
        if (products.isEmpty()) {
            System.out.println("Aucun produit à modifier.");
            return products;
        }
        
        displayProducts(products);
        System.out.print("Entrez le numéro du produit à modifier: ");
        int index = input.nextInt() - 1;
        input.nextLine();
        
        if (index >= 0 && index < products.size()) {
            System.out.print("Nouveau nom: ");
            String name = input.nextLine();
            System.out.print("Nouveau prix: ");
            double price = input.nextDouble();
            System.out.print("Nouveau stock: ");
            int stock = input.nextInt();
            input.nextLine();
            
            Products product = products.get(index);
            product.setName(name);
            product.setPrice(price);
            product.setStock(stock);
            
            System.out.println("Produit modifié avec succès!");
        } else {
            System.out.println("Index invalide.");
        }
        
        return products;
    }

    public static List<Products> deleteProduct(List<Products> products) {
        Scanner input = new Scanner(System.in);
        
        if (products.isEmpty()) {
            System.out.println("Aucun produit à supprimer.");
            return products;
        }
        
        displayProducts(products);
        System.out.print("Entrez le numéro du produit à supprimer: ");
        int index = input.nextInt() - 1;
        input.nextLine();
        
        if (index >= 0 && index < products.size()) {
            products.remove(index);
            System.out.println("Produit supprimé avec succès!");
        } else {
            System.out.println("Index invalide.");
        }
        
        return products;
    }

    public static List<Products> deleteAllProducts(List<Products> products) {
        products.clear();
        System.out.println("Tous les produits ont été supprimés!");
        return products;
    }


    public static List<Clients> addClient(List<Clients> clients) {
        Scanner input = new Scanner(System.in);
        System.out.print("Entrez le nom du client: ");
        String clientName = input.nextLine();

        System.out.print("Entrez le numéro de téléphone du client: ");
        int clientPhone = input.nextInt();
        
        System.out.print("Entrez l'email du client: ");
        String clientEmail = input.nextLine();
        input.nextLine();
        Clients client = new Clients(clientName, clientPhone, clientEmail );
        clients.add(client);
        
        System.out.println("Client " + clientName + " ajouté avec succès!"); 
        return clients;
    }

    public static void displayClients(List<Clients> clients) {
        if (clients.isEmpty()) {
            System.out.println("Aucun client disponible.");
        } else {
            System.out.println("\n=== Liste des clients ===");
            for (int i = 0; i < clients.size(); i++) {
                Clients client = clients.get(i);
                System.out.println(i + 1 + ". " + client.getName() + " - " + client.getPhone() + " - " + client.getEmail());
            }
        }
    }
    public static void menu() {
        Scanner input = new Scanner(System.in);
        List<Products> products = new ArrayList<>();
        List<Clients> clients = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n=== MENU GESTION PRODUITS ===");
            System.out.println("1. Ajouter un produit");
            System.out.println("2. Afficher les produits");
            System.out.println("3. Modifier un produit");
            System.out.println("4. Supprimer un produit");
            System.out.println("5. Vider tous les produits");
            System.out.println("6. Ajouter un client");
            System.out.println("7. Afficher les clients");
            System.out.println("8. Quitter");
            System.out.print("Votre choix: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    products = addProduct(products);
                    break;
                case 2:
                    displayProducts(products);
                    break;
                case 3:
                    products = updateProduct(products);
                    break;
                case 4:
                    products = deleteProduct(products);
                    break;
                case 5:
                    products = deleteAllProducts(products);
                    break;
                case 6:
                    clients = addClient(clients);
                    break;
                case 7:
                    displayClients(clients);
                    break;
                case 8:
                    System.out.println("Au revoir!");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        } while (choice != 8);
    }
}