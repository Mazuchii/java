public interface Idepartement<T> {
    public void ajouterDepartement(T t);
    public boolean rechercherDepartement(String nomDepartement);
    public boolean rechercherDepartement(T t);
    public void supprimerDepartement(T t);
    public void afficherDepartements();
    public void trierDepartementsParId();
    public void trierDepartementsParNomEtNombreEmployes();
}
