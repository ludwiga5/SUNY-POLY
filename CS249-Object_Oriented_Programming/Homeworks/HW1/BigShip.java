/*
 * File: BigShip.java
 * Author: Alex Ludwig
 * Course: CS249
 * Date: 10-26-2026
 *
 * Description:
 *   Driver program for the OceanLiner class. Prompts the user for a ship
 *   name, length (ft), and weight (lbs), stores them in an OceanLiner
 *   object, and prints the formatted ship information.
 *
 * Input:
 *   Line 1: ship name (text)
 *   Line 2: length and weight, separated by a space (integers)
 *           Ex. 297 11023000
 *
 * Output:
 *   The ship's name, length, and weight with metric conversions.
 */
package Homeworks.HW1;

import java.util.Scanner;

public class BigShip {

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);
        OceanLiner ship = new OceanLiner();

        System.out.println("Enter ship name: ");
        String name = inputScanner.nextLine();

        System.out.println("Enter length and weight: ");
        String line = inputScanner.nextLine();
        Scanner parseLine = new Scanner(line);
        int length = parseLine.nextInt();
        int weight = parseLine.nextInt();

        ship.setName(name);
        ship.setLength(length);
        ship.setWeight(weight);
        System.out.println(ship.toString());

        inputScanner.close();
        parseLine.close();
    }
}
