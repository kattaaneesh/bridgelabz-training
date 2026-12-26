
package com.capgemini.training.programmingelement.level1;

public class EarthVolume {
    public static void main(String[] args) {
        double radius = 6378;
        double pi = Math.PI;
        double kilometersPerMile = 1.6;

        double volumeKm = (4.0 / 3.0) * pi
                * Math.pow(radius, 3);

        double radiusMiles = radius / kilometersPerMile;
        double volumeMiles = (4.0 / 3.0) * pi
                * Math.pow(radiusMiles, 3);

        System.out.println("The volume of earth in cubic kilometers is "
                + volumeKm + " and cubic miles is " + volumeMiles);
    }
}
