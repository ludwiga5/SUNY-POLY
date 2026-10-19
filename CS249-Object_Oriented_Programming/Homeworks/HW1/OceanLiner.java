/*
 * File: OceanLiner.java
 * Author: Alex Ludwig
 * Course: CS249
 * Date: 10-26-2026
 *
 * Description:
 *   Defines the OceanLiner class, which stores a ship's name, length (ft),
 *   and weight (lbs). Provides getters and setters for each field, helper
 *   methods that return length and weight formatted with metric conversions,
 *   and a toString() method that returns all of the ship's data neatly formatted.
 */
package Homeworks.HW1;

public class OceanLiner {
	
    private String shipName = "";
    private int length = 0;
    private int weight = 0;

    // GETTERS

    /**
     * @return the OceanLiner 'shipName' variable
     */
    public String getName() {
        return shipName;
    }

    /**
     * @return the OceanLiner 'length' variable
     */
    public int getLength() {
        return length;
    }

    /**
     * Provides formatted OceanLiner length data
     *
     * @return the formatted output of OceanLiner 'length' in feet (ft) and meters (m)
     * Ex.
     * 42 ft. (12.80m)
     */
    public String getLengthString() {
        double lengthInMeters = length * 0.3048;
        return String.format("%d ft. (%.2f m)", length, lengthInMeters);
    }

    /**
     * @return the OceanLiner 'weight' variable
     */
    public int getWeight() {
        return weight;
    }

    /**
     * Provides formatted OceanLiner weight data
     *
     * @return the formatted output of OceanLiner 'weight' in pounds (lbs) and kilograms (kg)
     * Ex.
     * 238 lbs. (107.96kg)
     */
    public String getWeightString() {
        double weightInKg = weight * 0.4536;
        return String.format("%d lbs (%.2f kg)", weight, weightInKg);
    }

    // SETTERS

    /**
     * Sets the OceanLiner 'name' variable
     *
     * @param name     the name of the ocean liner 
     */
    public void setName(String name) {
        shipName = name;
    }

    /**
     * Sets the OceanLiner 'length' variable
     *
     * @param feet     the length of the ocean liner in feet (ft.)
     */
    public void setLength(int feet) {
        length = feet;
    }

    /**
     * Sets the OceanLiner 'weight' variable
     *
     * @param pounds     the weight of the ocean liner in pounds (lbs.)
     */
    public void setWeight(int pounds) {
        weight = pounds;
    }

    /**
     * Provides neatly formatted OceanLiner variable data
     *
     * @return the formatted output of OceanLiner variables
     * 
     * Ex.
     * NAME: The CrownPrincess
     * LENGTH: 297 ft. (90.53 m)
     * WEIGHT: 11023000 lbs. (50000781.60 kg)
     */
    public String toString() {
        String output = (
            "NAME: "+shipName+"\n"+
            "LENGTH: "+getLengthString()+"\n"+
            "WEIGHT: "+getWeightString()+"\n"
        );
        return output;
    }
}
