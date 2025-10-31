/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carrace;

import java.util.ArrayList;
import java.io.IOException;
import java.util.Random;

/**
 *
 * @author Gicely
 */
public class Race {
    //attributes to give the name of the race and the list of the cars
    private String name;
    private ArrayList<Object> cars;
    
    public Race(String name) {
        //its a construction to initializes the race with a name and an empty list of cars
        this.name = name;
        this.cars = new ArrayList<>();
    }

    public void addCar(Object car) {
        //this is a method to add car on the race and each race can have up to 6 cars (as required)
        if (cars.size() < 6) {
            cars.add(car);
        } else {
            System.out.println("Cannot add more than 6 cars to " + name);
        }
    }

    public void startRace() {
        //method to start the race
        System.out.println("🏁 Race: " + name);
        System.out.println("Competing Cars:");

        for (Object c : cars) {
            //display all car names and uses reflection to call the getName() method from each car
            try {
                System.out.println(c.getClass().getMethod("getName").invoke(c));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        System.out.println("\nActions during the race:");

        //loop that gives me just one action per car. The counter function here its to gives me action without too much rapetition.
        int counter = 0;
        while(counter < 3){
            for (Object c : cars) {
                try {
                    Random random = new Random();
                    int action = random.nextInt(3);

                    switch (action) {
                        case 0:
                            c.getClass().getMethod("boost").invoke(c);
                            break;
                        case 1:
                            c.getClass().getMethod("drift").invoke(c);
                            break;
                        case 2:
                            c.getClass().getMethod("repair").invoke(c);
                            break;
                    }
                    //print the cars updated stats after performing its action
                    System.out.println(c);
                    System.out.println();

                } catch (Exception e) { //to handle with error
                    e.printStackTrace();
                }
            }
            counter++;
        }
    }
}