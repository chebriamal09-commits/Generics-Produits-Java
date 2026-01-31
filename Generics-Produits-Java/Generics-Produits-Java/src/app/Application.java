package app;

import metier.MetierProduitImpl;
import model.Produit;

import java.util.List;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {
        MetierProduitImpl metier = new MetierProduitImpl();
        Scanner sc = new Scanner(System.in);

        boolean running = true;
        while (running) {
            printMenu();
            int choix = ConsoleUtils.readInt(sc, "Votre choix: ");

            switch (choix) {
                case 1:
                    afficherListe(metier);
                    break;
                case 2:
                    rechercherParId(metier, sc);
                    break;
                case 3:
                    ajouterProduit(metier, sc);
                    break;
                case 4:
                    supprimerProduit(metier, sc);
                    break;
                case 5:
                    running = false;
                    System.out.println("✅ Au revoir !");
                    break;
                default:
                    System.out.println("❌ Choix invalide. Réessayez.");
            }

            if (running) {
                System.out.println();
            }
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("====== MENU PRODUITS ======");
        System.out.println("1. Afficher la liste des produits.");
        System.out.println("2. Rechercher un produit par son id.");
        System.out.println("3. Ajouter un nouveau produit dans la liste.");
        System.out.println("4. Supprimer un produit par id.");
        System.out.println("5. Quitter ce programme.");
        System.out.println("===========================");
    }

    private static void afficherListe(MetierProduitImpl metier) {
        List<Produit> produits = metier.getAll();
        if (produits.isEmpty()) {
            System.out.println("Aucun produit dans la liste.");
            return;
        }
        System.out.println("--- Liste des produits (" + produits.size() + ") ---");
        for (Produit p : produits) {
            System.out.println(p);
        }
    }

    private static void rechercherParId(MetierProduitImpl metier, Scanner sc) {
        long id = ConsoleUtils.readLong(sc, "Entrer l'id du produit: ");
        Produit p = metier.findById(id);
        if (p == null) {
            System.out.println("❌ Produit introuvable (id=" + id + ").");
        } else {
            System.out.println("✅ Produit trouvé:");
            System.out.println(p);
        }
    }

    private static void ajouterProduit(MetierProduitImpl metier, Scanner sc) {
        long id = ConsoleUtils.readLong(sc, "Id: ");
        String nom = ConsoleUtils.readString(sc, "Nom: ");
        String marque = ConsoleUtils.readString(sc, "Marque: ");
        double prix = ConsoleUtils.readDouble(sc, "Prix: ");
        String description = ConsoleUtils.readString(sc, "Description: ");
        int stock = ConsoleUtils.readInt(sc, "Nombre en stock: ");

        Produit p = new Produit(id, nom, marque, prix, description, stock);

        try {
            metier.add(p);
            System.out.println("✅ Produit ajouté avec succès.");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private static void supprimerProduit(MetierProduitImpl metier, Scanner sc) {
        long id = ConsoleUtils.readLong(sc, "Entrer l'id du produit à supprimer: ");
        Produit p = metier.findById(id);
        if (p == null) {
            System.out.println("❌ Produit introuvable (id=" + id + ").");
            return;
        }
        metier.delete(id);
        System.out.println("✅ Produit supprimé (id=" + id + ").");
    }
}
