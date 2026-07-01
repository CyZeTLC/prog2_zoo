package de.cyzetlc.hsbi.zoo;

import de.cyzetlc.hsbi.animal.*;

import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;
import java.util.logging.StreamHandler;

public class ZooDemo {

    public static void main(String[] args) {
        Logger zooLogger = Logger.getLogger(Zoo.class.getName());
        zooLogger.setUseParentHandlers(false);

        StreamHandler outHandler = new StreamHandler(System.out, new SimpleFormatter()) {
            @Override
            public synchronized void publish(java.util.logging.LogRecord record) {
                super.publish(record);
                flush();
            }
        };
        outHandler.setLevel(Level.ALL);
        zooLogger.addHandler(outHandler);

        Zoo zoo = new Zoo();

        Aquarium aquarium = new Aquarium("Haifischbecken");
        aquarium.add(new Shark("Bruce"));
        aquarium.add(new Salmon("Dorie"));

        MammalHouse mammalHouse = new MammalHouse("Raubtierhaus");
        mammalHouse.add(new Cat("Felix"));
        mammalHouse.add(new Dog("Rex"));

        System.out.println("Log-Level: WARNING");
        zooLogger.setLevel(Level.WARNING);
        outHandler.setLevel(Level.WARNING);

        zoo.addEnclosure(aquarium);
        zoo.addEnclosure(mammalHouse);
        zoo.findEnclosureByName("Vogelhaus");

        System.out.println();
        System.out.println("Log-Level: INFO");
        zooLogger.setLevel(Level.INFO);
        outHandler.setLevel(Level.INFO);

        zoo.getAllAnimals();
        zoo.countAnimalsByType();

        System.out.println();
        System.out.println("Log-Level: FINE");
        zooLogger.setLevel(Level.FINE);
        outHandler.setLevel(Level.FINE);

        System.out.println(zoo.summary());
        zoo.getOvercrowdedEnclosures(1);

        System.out.println();
        System.out.println("Log-Level: SEVERE");
        zooLogger.setLevel(Level.SEVERE);
        outHandler.setLevel(Level.SEVERE);

        zoo.addEnclosure(new Aquarium("Haifischbecken"));
    }
}
