package com.bea;

import java.util.Scanner;

public class DogApp {
   static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        Dog dog1 = new Dog();

        String name = "Fred";
        int age = 4;
        String breed = "Poodle";



        System.out.print("What is you dog's name? ");
        dog1.setName(input.nextLine());
        System.out.print("What is your dog's age? ");
        dog1.setAge(input.nextInt());
        input.nextLine();
        System.out.print("What is your dog's breed? ");
        dog1.setBreed(input.nextLine());
        dog1.bark();
        System.out.print("What is your dog eating? ");
        dog1.eat(input.nextLine());


        Dog dog2 = new Dog(name, age, breed);

        System.out.println("\nWhat is you dog's name? " + dog2.getName());
        System.out.println("What is your dog's age?  " + dog2.getAge());
        System.out.println("What is your dog's breed? " + dog2.getBreed());
        dog2.bark();
        System.out.println("What is your dog eating?");
        dog2.eat("poop");


    }
}
