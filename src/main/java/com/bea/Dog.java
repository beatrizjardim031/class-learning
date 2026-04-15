package com.bea;

public class Dog {
    // fields are the class property
    private String name;
    private int age;
    private String breed;

    //constructors initializes the to-be object
    public Dog() {
        this.name = "";
        this.age = 0;
        this.breed = "";
    }

    // constructor 2 (it is useful if I have data already)
    public Dog(String name, int age, String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    // getters (reads a value from the variable) and setters (updates a value from the variable)
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }
//  methods (actions)
    public void bark() {
        System.out.printf("%s says: woof!%n", name);
    }
    public void eat(String food) {
        System.out.printf("%s is eating %s.%n", name, food);
    }


    
}
