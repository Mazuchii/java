public class Main {
    public static void main(String[] args) {
        DepartementHashSet gestion = new DepartementHashSet();
        Departement d1 = new Departement(1, "math", 10);
        Departement d2 = new Departement(3, "info", 12);
        Departement d3 = new Departement(2, "svt", 9);
        gestion.ajouterDepartement(d1);
        gestion.ajouterDepartement(d2);
        gestion.ajouterDepartement(d3);
        gestion.afficherDepartements();
        System.out.println("info" + gestion.rechercherDepartement("info"));
        gestion.trierDepartementsParId();
        gestion.trierDepartementsParNomEtNombreEmployes();
        gestion.supprimerDepartement(d2);
        gestion.afficherDepartements();
    }

}
