package tn.esprit.gestionzoo.entities;

import tn.esprit.gestionzoo.exceptions.InvalidAgeException;
import tn.esprit.gestionzoo.exceptions.ZooFullException;

public class Zoo {

    private static final int NUMBER_OF_CAGES = 3; // ✅ limité à 3 pour le test
    private Animal[] animals;
    private String name, city;
    private int nbrAnimals;

    public Zoo() {}

    public Zoo(String name, String city) {
        animals = new Animal[NUMBER_OF_CAGES];
        this.name = name;
        this.city = city;
    }

    // ✅ Instruction 32-34 : addAnimal avec exceptions
    public void addAnimal(Animal animal) throws ZooFullException, InvalidAgeException {

        // Vérification d’âge invalide
        if (animal.getAge() < 0) {
            throw new InvalidAgeException("Âge d’animal invalide : l’âge ne peut pas être négatif.");
        }

        // Vérification de la capacité
        if (nbrAnimals >= NUMBER_OF_CAGES) {
            throw new ZooFullException("Le zoo est plein, impossible d’ajouter un nouvel animal.");
        }

        // Vérifie si déjà présent
        if (searchAnimal(animal) != -1) {
            System.out.println("Animal déjà présent : " + animal.getName());
            return;
        }

        animals[nbrAnimals++] = animal;
        System.out.println(animal.getName() + " a été ajouté avec succès !");
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].getName().equals(animal.getName())) return i;
        }
        return -1;
    }

    public void displayAnimals() {
        System.out.println("\nListe des animaux de " + name + " :");
        if (nbrAnimals == 0) {
            System.out.println("Aucun animal pour le moment.");
            return;
        }
        for (int i = 0; i < nbrAnimals; i++) {
            System.out.println(animals[i]);
        }
        System.out.println("Total animaux : " + nbrAnimals);
    }

    @Override
    public String toString() {
        return "Zoo{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrAnimals=" + nbrAnimals +
                ", capacité=" + NUMBER_OF_CAGES +
                '}';
    }
}
