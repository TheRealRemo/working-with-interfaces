package com.pluralsight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Person> myFamily = new ArrayList<Person>();
        myFamily.add(new Person("Remo", "Price", 24));
        myFamily.add(new Person("Nyasia", "Price", 20));
        myFamily.add(new Person("Jaydon", "Price", 18));
        myFamily.add(new Person("Bill", "Swanekamp", 70));
        Collections.sort(myFamily);


        for (Person p: myFamily){
            System.out.println(p);
        }
    }


}
