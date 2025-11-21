class Employe implements Comparable<Employe> {

    private int id;
    private String nom;
    private String prenom;

    public Employe(int id, String nom, String prenom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
    }

    public int getId(){
        return id;
    }
    public String getNom() {
        return nom;
    }
    public String getPrenom() {
        return prenom;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employe employe = (Employe) obj;
        return id == employe.id;
    }

    @Override
    public String toString() {
        return prenom + nom + id ;
    }

    @Override
    public int compareTo(Employe other) {
        return Integer.compare(this.id, other.id);
    }
}