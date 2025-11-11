import java.util.*;

public class DepartementHashSet implements Idepartement<Departement> {
    private Set<Departement> departements= new HashSet<>() ;

    @Override
    public void ajouterDepartement(Departement departement) {
            departements.add(departement);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
            return false;
    }

    @Override
    public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);
    }

    @Override
    public void supprimerDepartement(Departement d) {
        if (departements.remove(d)) {
            System.out.println("Departement supprime");
        } else {
            System.out.println("Departement introuvable");
        }
    }

    @Override
    public void afficherDepartements() {
        for (Departement d : departements) {
            System.out.println(d);
        }

    }

    @Override
    public void trierDepartementsParId() {
        Set<Departement> treeSet = new TreeSet<>(Comparator.comparingInt(Departement::getId));
        treeSet.addAll(departements);
        treeSet.forEach(System.out::println);
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        Set<Departement> treeSet = new TreeSet<>(Comparator.comparing(Departement::getNomDepartement).thenComparingInt(Departement::getNombreEmployes));
        treeSet.addAll(departements);
        treeSet.forEach(System.out::println);
    }
}
