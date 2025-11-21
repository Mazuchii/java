class Departement {

    private String code;
    private String nom;

    public Departement(String code, String nom) {
        this.code = code;
        this.nom = nom;
    }

    public String getCode(){
        return code;
    }
    public String getNom(){
        return nom;
    }

    @Override
    public String toString() {
        return nom + code ;
    }
}