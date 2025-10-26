package LW06;

import java.util.ArrayList;
import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Pet> pets = new ArrayList<>();
        for (int x = 0; x >= 0; x++) {
            System.out.println("Enter Your pet Name: \n(if u end the entering  please Enter 'stop')");
            String name = scanner.next();
            if (name.equalsIgnoreCase("stop")) {
                break;
            }
            Pet pet;

            System.out.print("Enter Your Pet Type: ");
            String type = scanner.next();
            if (type.equalsIgnoreCase("c")) {
                pet = new Cat();

            } else {
                pet = new Dog();
            }
            pet.setName(name);
            pets.add(pet);


        }
        System.out.println("\nDOG LIST\n");
        for (Pet pet : pets) {
            if (pet instanceof Dog) {
                System.out.println("Pet Name: " + pet.getName());
            }

        }
        System.out.println("\nCAT LIST\n");
        for (Pet pet : pets) {
            if (pet instanceof Cat) {
                System.out.println("Pet Name: " + pet.getName());
            }

        }
    }
}