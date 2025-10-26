package LW06;

import java.util.ArrayList;
import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Pet> pets = new ArrayList<>();
        for (int x = 0; x >= 0; x++) {
            System.out.print("Enter Your pet Name \n(if u end the entering  please Enter 'stop'): ");
            String name = scanner.next();
            if (name.equalsIgnoreCase("stop")) {
                break;
            }
            Pet pet;

            System.out.print("Enter Your Pet Type: ");
            String type = scanner.next();
            if (type.equalsIgnoreCase("c")) {
                Cat myCat = new Cat();
                System.out.print("Enter coat color of your cat: ");
                myCat.setCoatColor(scanner.next());
                pet = myCat;


            } else {
                Dog myDog = new Dog();
                System.out.print("Enter weight of your Dog: ");
                myDog.setWeight(scanner.nextDouble());
                pet = myDog;

            }
            pet.setName(name);
            pets.add(pet);
            System.out.println();


        }
        System.out.println("\nPETS LIST\n");
        for (Pet pet : pets) {
            if (pet instanceof Cat) {
                String type = "Cat";
                System.out.println("PET NAME: " + pet.getName() + "    TYPE: " + type + "     COAT COLOR: " + ((Cat) pet).getCoatColor());
            }
            else{
                String type="Dog";
                System.out.println("PET NAME: " + pet.getName() + "    TYPE: " + type + "     WEIGHT: "+((Dog)pet).getWeight());
            }

        }
    }
}