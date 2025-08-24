/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.unittestdemo;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author dhars
 */
public class UnitTestDemo {


    // ---- Single-dimensional arrays (1D) ----
    // Cities (rows in our table)
    private static final String[] CITIES = {
        "Cape Town", "Johannesburg", "Port Elizabeth"
    };

    // Vehicle types (columns in our table)
    private static final String[] VEHICLE_TYPES = {
        "Car", "Motorbike"
    };
    
    private static int[][] accidents = new int[CITIES.length][VEHICLE_TYPES.length];
    
    private static int[] cityTotals = new int[CITIES.length];
    
    private static int maxCityIndex = 0;

    public static void main(String[] args) {


        populateCity();
        calculateCityTotals();
        calculateHighCity();
        printReport();

    }
    
    private static void populateCity(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter non-negative integers.\n");
        for (int city = 0; city < CITIES.length; city++) {
            System.out.println("City: " + CITIES[city]);
            for (int v = 0; v < VEHICLE_TYPES.length; v++) {
                accidents[city][v] = readNonNegativeInt(
                        sc,
                        "  Enter number of " + VEHICLE_TYPES[v] + " accidents in " + CITIES[city] + ": "
                );
            }
            System.out.println();
        }
        sc.close();
        
    }

    // Helper: safely read a non-negative integer from the user.
    private static int readNonNegativeInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int val = sc.nextInt();
                if (val >= 0) {
                    return val;
                } else {
                    System.out.println("  Error: value must be >= 0. Try again.");
                }
            } else {
                System.out.println("  Error: please enter a whole number. Try again.");
                sc.next(); // discard invalid token
            }
        }
    }
    
    private static void calculateCityTotals () {


        for (int city = 0; city < CITIES.length; city++) {
            int sumForCity = 0;
            for (int v = 0; v < VEHICLE_TYPES.length; v++) {
                sumForCity += accidents[city][v];
            }
            cityTotals[city] = sumForCity; 
        }
    }
    
    private static void calculateHighCity () {
        int maxCityIndex = 0;
        for (int i = 1; i < cityTotals.length; i++) {
            if (cityTotals[i] > cityTotals[maxCityIndex]) {
                maxCityIndex = i;
            }
        }
    }
    
 


    // Nicely formatted table using printf
    private static void printReport() {
        System.out.println("------------------------------------------------------");
        System.out.println("ROAD ACCIDENT REPORT");
        System.out.println("------------------------------------------------------");
        // Header
        // %-15s = left-align string in 15-width field; %10s = right-align in width 10
        System.out.printf("%-15s %10s %12s %10s%n", " ", "Car", "Motorbike", "Total");
        

        // Rows per city
        for (int city = 0; city < CITIES.length; city++) {
            int car = accidents[city][0];
            int bike = accidents[city][1];
            int total = cityTotals[city];

            System.out.printf("%-15s %10d %12d %10d%n", CITIES[city], car, bike, total);
        }

        // Totals row
        System.out.println("------------------------------------------------------");
        System.out.println("ROAD ACCIDENT TOTAL FOR EACH CITY");
        System.out.println("------------------------------------------------------");
        for ( int city = 0; city < CITIES.length; city++ ){
            System.out.println(CITIES[city] + " : " + cityTotals[city]);
        }

        // Highest accidents city
        System.out.println("City with the highest total accidents: " +CITIES[maxCityIndex]);
    }


}
