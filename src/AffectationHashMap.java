import java.util.*;

public class AffectationHashMap {
    private Map<Employe, Departement> affectations= new HashMap<>();

    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (affectations.containsKey(e)) {
            System.out.println("existe déja");
        } else {affectations.put(e, d);}
    }
    public void afficherEmployesEtDepartements() {
        for (Employe e : affectations.keySet()) {
            Departement d = affectations.get(e);
            System.out.println(e);
            System.out.println(d);
        }
    }
    public void supprimerEmploye(Employe e) {
        if (e == null) {
            System.out.println("erreur");
            return;
        }
        if (affectations.containsKey(e)) {
            affectations.remove(e);}
        else {
            System.out.println("n'existe pas ce employe");
        }
    }
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        if (affectations.containsKey(e) && affectations.get(e).equals(d)) {
            affectations.remove(e);
        } else {
            System.out.println("n'existe pas");
        }
    }
    public void afficherEmployes() {
        for (Employe e : affectations.keySet()) {
            System.out.println(e);
        }
    }
    public void afficherDepartements() {
        for (Departement d : affectations.values()) {
            System.out.println(d);
        }
    }

    public boolean rechercherEmploye(Employe e) {
        boolean test = affectations.containsKey(e);
        return test;
    }

    public boolean rechercherDepartement(Departement d) {
        boolean test = affectations.containsValue(d);
        return test;
    }

    public TreeMap<Employe, Departement> trierMap() {
        TreeMap<Employe, Departement> trie = new TreeMap<>(affectations);
        for (Employe e : trie.keySet()) {
            System.out.println(trie.get(e));
        }
        return trie;
    }
}