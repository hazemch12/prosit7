package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;
import tn.esprit.gestionzoo.exceptions.*;

public class ZooManagement {

    public static void main(String[] args) {

        Zoo myZoo = new Zoo("Mini Zoo", "Ariana");

        Animal lion = new Animal("Feline", "Simba", 8, true);
        Animal dog = new Animal("Canine", "Rex", 3, true);
        Animal fish = new Animal("Fish", "Nemo", 1, false);
        Animal old = new Animal("Feline", "ErrorCat", -2, true); // âge invalide

        // ✅ Test des exceptions
        try {
            myZoo.addAnimal(lion);
        } catch (ZooFullException | InvalidAgeException e) {
            System.err.println(e.getMessage());
        }
        myZoo.displayAnimals();

        try {
            myZoo.addAnimal(dog);
        } catch (ZooFullException | InvalidAgeException e) {
            System.err.println(e.getMessage());
        }
        myZoo.displayAnimals();

        try {
            myZoo.addAnimal(fish);
        } catch (ZooFullException | InvalidAgeException e) {
            System.err.println(e.getMessage());
        }
        myZoo.displayAnimals();

        // ✅ Test zoo plein
        try {
            Animal extra = new Animal("Bird", "Coco", 2, false);
            myZoo.addAnimal(extra);
        } catch (ZooFullException | InvalidAgeException e) {
            System.err.println("⚠️ " + e.getMessage());
        }

        // ✅ Test âge invalide
        try {
            myZoo.addAnimal(old);
        } catch (ZooFullException | InvalidAgeException e) {
            System.err.println("⚠️ " + e.getMessage());
        }

        System.out.println("\nÉtat final du zoo :");
        myZoo.displayAnimals();
    }
}
