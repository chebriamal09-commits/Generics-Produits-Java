package metier;

import model.Produit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MetierProduitImpl implements IMetier<Produit> {

    private final List<Produit> produits = new ArrayList<>();

    public MetierProduitImpl() {
        // Données initiales (optionnel) pour tester rapidement
        produits.add(new Produit(1, "Clavier", "Logitech", 199.0, "Clavier mécanique", 10));
        produits.add(new Produit(2, "Souris", "Razer", 249.0, "Souris gaming", 7));
        produits.add(new Produit(3, "Casque", "Sony", 799.0, "Casque Bluetooth", 5));
    }

    @Override
    public void add(Produit o) {
        // On évite les doublons d'id
        if (findById(o.getId()) != null) {
            throw new IllegalArgumentException("Un produit avec cet id existe déjà: " + o.getId());
        }
        produits.add(o);
    }

    @Override
    public List<Produit> getAll() {
        return Collections.unmodifiableList(produits);
    }

    @Override
    public Produit findById(long id) {
        for (Produit p : produits) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    @Override
    public void delete(long id) {
        Produit p = findById(id);
        if (p != null) {
            produits.remove(p);
        }
    }
}
