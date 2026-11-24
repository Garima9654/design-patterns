package org.example.bridge;

public class BridgeTest {
    public static void main(String args[]){
        Product p1= new GearLocking("Gear locking system");
        Product p2= new CentralLocking("Central locking system");

        Car c1 = new BigWheel(p1, "BigWheel xz model");
        c1.produceProduct();
        c1.assemble();
        c1.printDetails();

        System.out.println();

        Car c2 = new Motoren(p2, "Motoren lm model");
        c2.produceProduct();
        c2.assemble();
        c2.printDetails();

        System.out.println();

        Car c3= new Motoren(p2, "Motoren lm model");
        c3.produceProduct();
        c3.assemble();
        c3.printDetails();
    }
    /*
    instead of creating 4 classes like MotorenGearLocking, MotorenCentralLocking,
    BigWheelGearLocking, BigWheelCentralLocking we created a bridge as Product for centrallocking and gearlocking
    Car for BigWheel and Motoren and connected them
    - Ab pehle product banta hai gearlocking or centrallocking ka
    - fir use company specific create or assemble krke bhej diya jata hai
    **/
}
