package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

import java.util.Arrays;
import java.util.Scanner;

public class ZooManagement {
    int nbrCages;
    String zooName;
    public static void main(String[] args) {
        /*Scanner scanner = new Scanner(System.in);
        ZooManagement zooManagement = new ZooManagement();

        System.out.println("Enter the name of the zoo");
        String zooName = scanner.nextLine();
        while(zooName.isEmpty()){
            System.out.println("Enter the name of the zoo");
            zooName = scanner.nextLine();
        }
        zooManagement.zooName = zooName;

        System.out.println("Enter the number of cages");
        zooManagement.nbrCages = scanner.nextInt();
        while(zooManagement.nbrCages < 0){
            System.out.println("Enter Un nombre positive");
            zooManagement.nbrCages = scanner.nextInt();
        }
        System.out.println("Le zoo " + zooManagement.zooName + " contient " + zooManagement.nbrCages + " cages.");

        scanner.close();*/
        Animal lion = new Animal("Mazu", "Lion", 18, true);
        Animal tiger = new Animal("Felidae", "Tiger", 12, true);
        Animal giraffe = new Animal("Giraffe", "Giraffe", 13, true);
        Animal david = new Animal("David", "David", -20, true);
        Zoo zoo = new Zoo("belvedere", "Tunis", 10);
        Zoo zoo2 = new Zoo("", "Tunis", 10);
        //Aquatic a1 = new Aquatic("fish", "shark",8,false, "sea");
        Terrestrial t1 = new Terrestrial("mamal", "lion",8,false, 8);
        Dolphin d1 = new Dolphin("testt", "dol", 10, false, "test", 20);
        Penguin p1 = new Penguin("penguin", "lion",8,false, "testt",12);
        //Aquatic a2 = new Aquatic("Fish", "Nemo", 2, false, "ocean");
        Dolphin d2 = new Dolphin("Dolphin", "Flipper", 5, true, "sea", 25.5f);
        Penguin p2 = new Penguin("Penguin", "Pingu", 3, false, "antarctica", 30.0f);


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

        //System.out.println(a1.toString());
        System.out.println(t1.toString());
        System.out.println(d1.toString());
        System.out.println(p1.toString());
        d1.swim();
        p1.swim();
        //a1.swim();
        //zoo.addAquaticAnimal(a2);
        zoo.addAquaticAnimal(d2);
        zoo.addAquaticAnimal(p2);
        zoo.aquaticSwim();
        System.out.println("Max penguin depth: " + zoo.maxPenguinSwimmingDepth());
        zoo.displayNumberofAquaticsByType();
    }
}
