package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {
    public static List<Vehicle> readFile() {
        try {
            return tryReadFile();
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage());
            return null;
        }
    }

    private static List<Vehicle> tryReadFile() throws FileNotFoundException {
        List<Vehicle> vehicleList = new ArrayList<>();
        File file = new File("jaribt.txt");

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] lineArrey = line.split(":");

                Vehicle vehicle = new Vehicle();
                vehicle.setPlate(lineArrey[0]);
                vehicle.setBrand(lineArrey[1]);
                vehicle.setYear(Integer.parseInt(lineArrey[2]));
                vehicle.setFuel(lineArrey[3]);
                vehicle.setPrice(Integer.parseInt(lineArrey[4]));

                boolean hasClimate = false;
                if (lineArrey[5].equals("1")) {
                    hasClimate = true;
                }
                vehicle.setClimate(hasClimate);
                vehicle.setPermission(LocalDate.parse(lineArrey[6]));
                System.out.println(vehicle.getPermission());
                vehicleList.add(vehicle);
            }
        }
        
        return vehicleList;
    }
}