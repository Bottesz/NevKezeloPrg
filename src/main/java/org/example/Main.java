package org.example;

import java.nio.file.Files;
import java.nio.file.Path;


public class Main {
    public static void main(String[] args) {
        try {
            String tartalom = Fajlkezelo.nevBeolvasas("sajat_nevem.txt");

            Nevkezelo kezelo = new Nevkezelo(tartalom);

            System.out.println("Eredeti név: " + tartalom);
            System.out.println("Monogram: " + kezelo.getMonogram());
            System.out.println("Cserélt név: " + kezelo.getCsereltnev());
            System.out.println("Betű statisztika (ABC sorrendben):");

            kezelo.getBetuStatisztika().forEach((betu, db) -> {
                System.out.println("'" + betu + "': " + db + " db");
            });

        } catch (Exception e) {
            System.err.println("Hiba! Ellenőrizd a fájlt: " + e.getMessage());
        }
    }
}

