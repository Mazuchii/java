package tn.esprit.gestionzoo.entities;

public class Penguin extends Aquatic {
    public float getSwimmingdepth() {
        return swimmingdepth;
    }

    public void setSwimmingdepth(float swimmingdepth) {
        this.swimmingdepth = swimmingdepth;
    }

    private float swimmingdepth;

    public Penguin(String family, String name, int age, boolean isMammal, String habitat, float swimmingdepth) {
        super(family, name, age, isMammal, habitat);
        this.swimmingdepth = swimmingdepth;
    }

    public String toString() {
        return super.toString() + " Swimming depth: " + swimmingdepth;
    }
    @Override
    public void swim() {
        System.out.println("This penguin is swimming");
    }
}
