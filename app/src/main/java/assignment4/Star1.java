package assignment4;

import java.util.ArrayList;

/**
 * The class Star.
 */

public class Star1 extends HeavenlyBody {
  private ArrayList<Planet1> planets;

  /**
   * Constructor for Star.
   */

  public Star1(String name, int avgRadiusInKm) {
    super(name, avgRadiusInKm);
    planets = new ArrayList<>();
  }

  /**
   * Adds all planets which belong to the star.
   */

  public Planet1 addPlanet(String name, int avgRadiusInKm, double avgOrbitRadiusInKm) {
    Planet1 planet = new Planet1(name, avgRadiusInKm, avgOrbitRadiusInKm);
    planets.add(planet);
    return planet;
  }

  /**
   * Returns array with all stars, planets and moons.
   */

  public HeavenlyBody[] getHeavenlyBodies() {
    ArrayList<HeavenlyBody> celestialBodies = new ArrayList<>();
    
    celestialBodies.add(new Star1(this.getName(), this.getAvgRadiusInKm()));
    for (Planet1 planet : planets) {
      for (HeavenlyBody body : planet.getHeavenlyBodies()) {
        celestialBodies.add(body);
      }
    }
    return celestialBodies.toArray(new HeavenlyBody[0]);
  }
  

  protected void checkAvgRadiusInKm(int radius) {
    if (radius < 16700 || radius > 2000000) {
      throw new IllegalArgumentException("Star cannot be smaller than 16700km and not larger than 2000000km");
    }
  }

  /**
   * Returns print in a string of all objects.
   */

  public String toString() {
    String result = "Star: " + this.getName() + ", average radius "
        + this.getAvgRadiusInKm() + "km\n";
    for (Planet1 planet : planets) {
      for (HeavenlyBody moon : planet.getHeavenlyBodies()) {
        result += moon.toString();
      }
    }
    return result;
  }

  public ArrayList<Planet1> getPlanets() {
    ArrayList<Planet1> copy = new ArrayList<>(planets);
    return copy;
  }

  public double getAvgOrbitRadiusInKm() {
    return 0;
  }

  public void removePlanet(Planet1 planet) {
    planets.remove(planet);
  }
}