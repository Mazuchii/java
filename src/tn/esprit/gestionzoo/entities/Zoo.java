package tn.esprit.gestionzoo.entities;

public class Zoo{
    private Animal[] animals = new Animal[25];
    private String name;
    private String city;
    private int nbrCages;
    private Aquatic[] aquaticAnimals = new Aquatic[10];
    public Zoo(String name, String city, int nbrCages){
        this.name = name;
        this.city = city;
        this.nbrCages = 25;
        this.animals = new Animal[nbrCages];
        this.aquaticAnimals = new Aquatic[10];
    }

    public Animal[] getAnimals() {
        return animals;
    }

    public void setAnimals(Animal[] animals) {
        this.animals = animals;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getNbrCages() {
        return nbrCages;
    }

    public void setNbrCages(int nbrCages) {
        this.nbrCages = nbrCages;
    }

    public Aquatic[] getAquaticAnimals() {
        return aquaticAnimals;
    }

    public void setAquaticAnimals(Aquatic[] aquaticAnimals) {
        this.aquaticAnimals = aquaticAnimals;
    }

    public void displayZoo(){
        if (name.equals("")){
            System.out.println("Le nom du "+ name + " est vide");
        }
        System.out.println("Name: " + this.name + " City: " + this.city + " Nbr Cages: " + this.nbrCages);
    }
    /*public String toString(){
       return "Name: " + this.name + " City: " + this.city + " Nbr Cages: " + this.nbrCages;
    }*/
    public boolean addAnimal(Animal animal) {
        if (isZooFull(animal)) {
            System.out.println("Le zoo est plein !");
            return false;
        }
        if (searchAnimal(animal) != -1) {
            System.out.println("Cet animal existe déjà !");
            return false;
        }
        if (animal.getAge() < 0){
            System.out.println("L'Aage du l'animal " +animal.getName() + " doit etre positive");
            return false;
        }

        for (int i = 0; i < nbrCages; i++) {
            if (animals[i] == null) {
                animals[i] = animal;
                System.out.println("Animal ajouté : " + animal.getName());
                return true;
            }
        }


        System.out.println("Le zoo est plein !");
        return false;
    }

    public void addAquaticAnimal(Aquatic a) {
        int aquaticcount = 0;
        if (aquaticcount < aquaticAnimals.length) {
            aquaticAnimals[aquaticcount] = a;
            aquaticcount += 1;
            System.out.println("added to the zoo");
        }else{
            System.out.println("Zoo est plein !");
        }
    }
    public void aquaticSwim() {
        for (int i = 0; i < aquaticAnimals.length; i++) {
            if (aquaticAnimals[i] != null) {
                aquaticAnimals[i].swim();
            }
        }
    }

    public float maxPenguinSwimmingDepth(){
        int maxdepth = 0;
        for (int i = 0; i < aquaticAnimals.length; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                Penguin p = (Penguin) aquaticAnimals[i];
                if (p.getSwimmingdepth()  > maxdepth) {
                    maxdepth = (int) p.getSwimmingdepth();
                }
            }
        }
        return maxdepth;
    }
    public void displayNumberofAquaticsByType(){
        int dolphinCount = 0;
        int PenguinCount = 0;

        for (int i = 0; i < aquaticAnimals.length; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                PenguinCount++;
            }else if ( aquaticAnimals[i] instanceof Dolphin) {
                dolphinCount++;
                }

            }
        System.out.println("Number of dolphins: " + dolphinCount);
        System.out.println("Number of penguins: " + PenguinCount);
        }


    public void displayAnimals() {
        System.out.println("Animaux dans le zoo:");
        for (Animal a : animals) {
            if (a != null) {
                System.out.println("- " + a.getName() + " (" + a.getFamily() + "), Age: " + a.getAge() + ", Mammal: " + a.isMammal());
            }
        }
    }
    public int searchAnimal(Animal animal) {
        for (int i = 0; i < this.animals.length; i++) {
            if (this.animals[i] != null && this.animals[i].getName().equals(animal.getName())){
                return i;
            }
        }
        return -1;
    }
    public boolean removeAnimal(Animal animal) {
        for (int i = 0; i < nbrCages; i++) {
            if (animals[i] != null && animals[i].getName().equals(animal.getName())) {
                animals[i] = null;
                System.out.println("Animal supprimé : " + animal.getName());
                return true;
            }
        }
        System.out.println("Animal non trouvé");
        return false;
    }
    public boolean isZooFull(Animal animal) {
        for (int i = 0; i < nbrCages; i++) {
            if (animals[i] == null) {
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args) {
        //Scanner input = new Scanner(System.in);
        Animal lion = new Animal("Mazu","Lion",18,true);
        Animal tiger = new Animal("Felidae", "Tiger", 12, true);
        Animal giraffe = new Animal("Giraffe", "Giraffe", 13, true);
        Animal david = new Animal("David", "David", -20, true);
        Zoo zoo = new Zoo("belvedere", "Tunis", 10);
        Zoo zoo2= new Zoo("", "Tunis", 10);

        zoo.addAnimal(lion);
        zoo.addAnimal(tiger);
        //zoo.addAnimal(tiger);
        zoo.addAnimal(giraffe);
        zoo.addAnimal(david);

        /*lion.family = "Mazu";
        lion.name = "Lion";
        lion.age = 25;
        lion.isMammal = true;

        zoo.animal[0] = lion;
        zoo.name = "belvedere";
        zoo.city = "Tunis";
        zoo.nbrCages = 10;*/

        //System.out.println("Zoo:" + zoo.name + "city:" + zoo.city + "nbrCages:" + zoo.nbrCages + "animal:" + zoo.animal[0].name  );
        zoo.displayZoo();
        zoo2.displayZoo();
        int test = zoo.searchAnimal(tiger);
        System.out.println("la case du l'animal tiger est " + test);
        zoo.displayAnimals();
        zoo.removeAnimal(giraffe);
        /*System.out.println(zoo);
        System.out.println(zoo.toString());*/
        /*if (zoo.isZooFull()) {
            System.out.println("Le zoo est plein !");
        } else {
            System.out.println("Le zoo a encore de la place.");
        }*/

    }


}