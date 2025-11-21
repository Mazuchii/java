public class Main {
    public static void main(String[] args) {

        AffectationHashMap gestion = new AffectationHashMap();

        Employe e1 = new Employe(204, "jhon", "jed");
        Employe e2 = new Employe(22, "alex", "tred");

        Departement d1 = new Departement("c", "d1");
        Departement d2 = new Departement("cc", "d2");
        Departement d3 = new Departement("ccc", "d3");

        gestion.ajouterEmployeDepartement(e1, d1);
        gestion.ajouterEmployeDepartement(e2, d2);


        gestion.afficherEmployes();
        gestion.afficherDepartements();
        gestion.afficherEmployesEtDepartements();
        gestion.afficherEmployesEtDepartements();

        gestion.supprimerEmployeEtDepartement(e2, d2);
        gestion.supprimerEmploye(e1);

        gestion.rechercherEmploye(e2);
        gestion.rechercherDepartement(d1);

        gestion.trierMap();
    }
}