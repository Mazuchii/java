package tn.esprit.gestionzoo.entities;

public class Dolphin extends Aquatic {
    private float swimmingspeed;

    public Dolphin(String family, String name, int age, boolean isMammal, String habitat ,float swimmingdspeed) {
        super(family, name, age, isMammal, habitat);
        this.swimmingspeed = swimmingdspeed;

    }

    public String toString(){
        return super.toString() + "swimming speed: " + swimmingspeed;
    }
    @Override
    public void swim() {
        System.out.println("This dolphin is swimming");
    }

}
