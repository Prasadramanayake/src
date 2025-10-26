package LW06;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Pet> pets = new ArrayList<>();
        ArrayList<Pet> dogs =new ArrayList<>();
        ArrayList<Pet> cats =new ArrayList<>();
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
                cats.add(pet);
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
        System.out.println("\nIf You want to ADD or REMOVE pets,\nchoose the selection NUMBER from below list");
        System.out.print("1.Add Cat\n2.Add Dog\n3.Remove Cat\n4.Remove Dog\n0.Quit\n\nENTER SELECTION:");
        int selection= scanner.nextInt();
        Pet pet;
        switch(selection){
            case 1:
                System.out.print("\nEnter Your Cat Name: ");
                pet=new Cat();
                pet.setName(scanner.next());
                cats.add(pet);
                break;
            case 2:
                System.out.print("\nEnter Your Dog Name: ");
                pet=new Dog();
                pet.setName(scanner.next());
                System.out.print("Enter weight of your dog: ");
                Dog newDog=new Dog();
                newDog.setWeight(scanner.nextDouble());
                dogWeights.add(newDog.getWeight());
                dogs.add(pet);
                break;
            case 3:
                System.out.print("\nEnter CAT NAME that you want to REMOVE: ");
                String removeName= scanner.next();
                for(int i = 0; i < cats.size(); i++){
                    String name = cats.get(i).getName();
                    if(name.equalsIgnoreCase(removeName)){
                        cats.remove(i);
                        break;
                    }
                }
                break;
            case 4:
                System.out.print("\nEnter DOG NAME that you want to REMOVE: ");
                String removeNames= scanner.next();
                for(int i = 0; i < dogs.size(); i++){
                    String name= dogs.get(i).getName();
                    if(name.equalsIgnoreCase(removeNames)){
                        dogs.remove(i);
                        dogWeights.remove(i);
                        break;
                    }
                }
                break;
            case 0:
                break;
        }
        System.out.println("\n___CAT LIST___\n");
        for(Pet pet1 :cats){
            System.out.println("Pet Name: " + pet1.getName());
        }

        System.out.println("\n------------------------------------------------");

        System.out.println("\n___DOG LIST___\n");
        double sum =0;
        int x=0;
        for (Pet pet1 : dogs) {
            sum += dogWeights.get(x);
            x++;
            System.out.println("Pet Name: " + pet1.getName());
        }


        DecimalFormat decimalFormat=new DecimalFormat("0.00");
        dogWeights.sort(null);
        double average=sum/dogWeights.size();
        if(dogWeights.size()!=0) {
            double max = dogWeights.get(dogWeights.size() - 1);
            double min = dogWeights.get(0);
            System.out.println("WEIGHT AVERAGE: "+decimalFormat.format(average)+"\nMAXIMUM WEIGHT: "+decimalFormat.format(max)+"\nMINIMUM WEIGHT: "+decimalFormat.format(min));

        }else{
            System.out.println("There is no Dogs to display!!!");
        }
        System.out.println("------------------------------------------------");

    }

}


