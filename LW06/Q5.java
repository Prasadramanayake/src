package LW06;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Pet> pets = new ArrayList<>();
        ArrayList<Pet> dogs =new ArrayList<>();
        ArrayList<Double> dogWeights=new ArrayList<>();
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
                pet = new Cat();
                System.out.println();

            } else {
                System.out.print("Enter weight of your dog: ");
                Dog myDog =new Dog();
                myDog.setWeight(scanner.nextDouble());
                dogWeights.add(myDog.getWeight());
                pet = new Dog();
                dogs.add(pet);
                System.out.println();
            }
            pet.setName(name);
            pets.add(pet);


        }
        System.out.println("\n___CAT LIST___\n");
        for(Pet pet:pets){
            if(pet instanceof Cat){
                System.out.println("Pet Name: " + pet.getName());
            }
        }
        System.out.println("------------------------------------------------");
        System.out.println("\n___DOG LIST___\n");
        double sum =0;
        int x=0;
        for (Pet pet : dogs) {
            sum += dogWeights.get(x);
            x++;
            System.out.println("Pet Name: " + pet.getName());
        }


        DecimalFormat decimalFormat=new DecimalFormat("0.00");
        dogWeights.sort(null);
        double average=sum/dogWeights.size();
        double max= dogWeights.get(dogWeights.size()-1);
        double min=dogWeights.get(0);
        System.out.println("WEIGHT AVERAGE: "+decimalFormat.format(average)+"\nMAXIMUM WEIGHT: "+decimalFormat.format(max)+"\nMINIMUM WEIGHT: "+decimalFormat.format(min));
        System.out.println("------------------------------------------------");
        }
    }

