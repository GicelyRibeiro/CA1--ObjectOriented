/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carrace;

/**
 *
 * @author Gicely
 */
public class ElectricCar {
    //attributes about the car
    protected String name;
    protected int speed;
    protected int acceleration;
    protected int handling;
    protected int durability;
    
    //construction - initializes given stats
    public ElectricCar(String name, int speed, int acceleration, int handling, int durability) {
        this.name = name;
        this.speed = speed;
        this.acceleration = acceleration;
        this.handling = handling;
        this.durability = durability;
    }
    
    //getting - return the current values of each attribute

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }

    public int getAcceleration() {
        return acceleration;
    }

    public int getHandling() {
        return handling;
    }

    public int getDurability() {
        return durability;
    }
    
    //setting - allow modification of car stats if needed

    public void setName(String name) {
        this.name = name;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setAcceleration(int acceleration) {
        this.acceleration = acceleration;
    }

    public void setHandling(int handling) {
        this.handling = handling;
    }

    public void setDurability(int durability) {
        this.durability = durability;
    }
    
    //toString() Method - returns a readable summary of the cars current stats
    @Override
    public String toString() {
        return name + " [Speed: " + speed + ", Accel: " + acceleration + ", Handling: " + handling + ", Durability: " + durability + "]";
    }
    
    //action Methods - define how electric cars behave during a race
    public void boost() {
        System.out.println(name + " is boosting at top speed!");
        speed += 15;
        acceleration += 5;
    }

    public void drift() {
        System.out.println(name + " performs a sharp drift!");
        handling += 5;
        speed -= 2;
    }

    public void repair() {
        System.out.println(name + " is getting repaired in the pit stop!");
        durability += 10;
        if (durability > 100) durability = 100;
    }
    
    
}
