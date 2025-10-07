package tn.esprit.gestionzoo.entities;

public class Penguin extends Aquatic {
    private float swimmingdepth;

    public Penguin(String family, String name, int age, boolean isMammal, String habitat, float swimmingdepth) {
        super(family, name, age, isMammal, habitat);
        this.swimmingdepth = swimmingdepth;
    }

    public String toString() {
        return super.toString() + " Swimming depth: " + swimmingdepth;
    }
}
