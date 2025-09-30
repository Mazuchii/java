package tn.esprit.gestionzoo.entities;

public class Zoo{
    private Animal[] animals = new Animal[25];
    private String name;
    private String city;
    private int nbrCages;
    public Zoo(String name, String city, int nbrCages){
        this.name = name;
        this.city = city;
        this.nbrCages = 25;
        this.animals = new Animal[nbrCages];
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

    public void displayZoo(){
        if (name.equals("")){
            System.out.println("Le nom du "+ name + " est vide");
        }
        System.out.println("Name: " + this.name + " City: " + this.city + " Nbr Cages: " + this.nbrCages);
    }
    /*public String toString(){
        System.out.println("Name: " + this.name + " City: " + this.city + " Nbr Cages: " + this.nbrCages);
        return null;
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