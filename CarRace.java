/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package carrace;

/**
 *
 * @author Gicely
 */
public class CarRace {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //Create Cars - Each car belongs to a specific category (Sports, SUV, Truck, Electric)
        Ferrari ferrari = new Ferrari();
        Porsche porsche = new Porsche();
        RangeRover rangeRover = new RangeRover();
        ToyotaRAV4 rav4 = new ToyotaRAV4();
        FordF150 ford = new FordF150();
        RAM1500 ram = new RAM1500();
        TeslaS tesla = new TeslaS();
        NissanLeaf nissan = new NissanLeaf();

        //This part called race1 and race2 its to create a race with the cars
        //RACE 1
        Race race1 = new Race("Dublin city center!");
        race1.addCar(ferrari);
        race1.addCar(porsche);
        race1.addCar(rangeRover);
        race1.addCar(rav4);
        race1.addCar(ford);
        race1.addCar(tesla);

        //RACE 2
        Race race2 = new Race("Malahide Challenge");
        race2.addCar(ram);
        race2.addCar(nissan);
        race2.addCar(ferrari);
        race2.addCar(porsche);
        race2.addCar(rav4);
        race2.addCar(rangeRover);

        //Start both races
        System.out.println("=== Starting Races ===\n");
        
        //Begin the first and second race and display the results
        race1.startRace();
        System.out.println();
        race2.startRace();
        
    }
    
}
