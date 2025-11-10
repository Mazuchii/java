public class mainTest {
    public static void main(String[] args) {
        SocieteList s =new SocieteList();
        s.ajouterEmploye(new Employe(2,"med","ali","IT",2));
        s.ajouterEmploye(new Employe(1,"Amal","Saad","IT",1));

        s.displayEmploye();
        System.out.println("recherche med" + s.rechercheEmployer("med"));
        s.trierEmployerParID();
        s.displayEmploye();
    }
}
