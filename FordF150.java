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
public class FordF150 extends TruckCar {
    public FordF150() {
        super("Ford F-150", 60, 55, 70, 95);
    }
}

