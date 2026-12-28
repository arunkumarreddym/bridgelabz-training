package com.capgemini.training.programmingelement.level1;

/**
 * Calculate the volume of Earth.
 */
public class EarthVolume {
    public static void main(String[] args) {
        double radiusKm = 6378;
        final double KM_PER_MILE = 1.6;
        final double SPHERE_FACTOR = 4.0 / 3.0;
        double radiusMiles = radiusKm / KM_PER_MILE;
        double volumeKm = SPHERE_FACTOR * Math.PI * Math.pow(radiusKm, 3);
        double volumeMiles = SPHERE_FACTOR * Math.PI * Math.pow(radiusMiles, 3);
        System.out.printf("The volume of earth in cubic kilometers is %.2f "
                + "and cubic miles is %.2f%n", volumeKm, volumeMiles);
    }
}
