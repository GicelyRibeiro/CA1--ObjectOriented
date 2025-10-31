/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carrace;

/**
 *
 * @author Gicely
 */

//this method calls the parent class constructor and passes specific stats:name, speed, acceleration, handling, and durability.
public class Ferrari extends SportsCar {
    public Ferrari() {
        super("Ferrari", 90, 85, 80, 60);
    }
}

