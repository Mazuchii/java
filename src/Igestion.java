public interface Igestion<T> {
    public void ajouterEmploye(T t);
    public void supprimerEmploye(T t);
    public boolean rechercheEmploye(T t);
    public boolean rechercheEmployer(String nom);
    public void displayEmploye();
    public void trierEmployerParID();
    public void trierEmployerParNomDepartementetGrade();
}
