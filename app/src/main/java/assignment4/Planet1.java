package assignment4;

import java.util.ArrayList;

/**
 * The class Planet.
 */

public class Planet1 extends HeavenlyBody {
  private double avgOrbitRadiusInKm;
  private ArrayList<Moon1> moons;

  /**
  * Constructor for Planet, checks orbits radius and sets it.
  */

  protected Planet1(String name, int avgRadiusInKm, double avgOrbitRadiusInKm) {
    super(name, avgRadiusInKm);
    if (avgOrbitRadiusInKm < 18000) {
      throw new IllegalArgumentException("Minimum orbit radius of a Planet is 18000km");
    }
    this.avgOrbitRadiusInKm = avgOrbitRadiusInKm;
    this.moons = new ArrayList<Moon1>();
  }

  /**
  * Adds all moons which belongs to the planet.
  * Also checks that moon isnt larger than half of planets size.
  */

  public Moon1 addMoon(String name, int avgRadiusInKm, double avgOrbitRadiusInKm) {
    Moon1 moon = new Moon1(name, avgRadiusInKm, avgOrbitRadiusInKm);
    if (avgRadiusInKm > (getAvgRadiusInKm() / 2)) {
      throw new IllegalArgumentException(
        "Moon radius cannot be larger than half the planet's radius");
    }
    moons.add(moon);
    return moon;
  }

  /**
  * Returns array with all planets and moons.
  */

  public HeavenlyBody[] getHeavenlyBodies() {
    ArrayList<HeavenlyBody> planetmoons = new ArrayList<>();
    planetmoons.add(new Planet1(this.getName(),
        this.getAvgRadiusInKm(), this.avgOrbitRadiusInKm));
    for (Moon1 moon : moons) {
      planetmoons.add(new Moon1(moon.getName(),
          moon.getAvgRadiusInKm(), moon.getAvgOrbitRadiusInKm()));
    }
    return planetmoons.toArray(new HeavenlyBody[0]);
  }

  protected void checkAvgRadiusInKm(int radius) {
    if (radius < 2000 || radius > 200000) {
      throw new IllegalArgumentException(
        "Planet cannot be smaller than 2000km and not larger than 200000km");
    }
  }

  public String toString() {
    return "  Planet: " + super.toString() + ", average orbit radius "
      + getAvgOrbitRadiusInKm() + "km\n";
  }

  public double getAvgOrbitRadiusInKm() {
    return avgOrbitRadiusInKm;
  }

  public ArrayList<Moon1> getMoons() {
    ArrayList<Moon1> copy = new ArrayList<>(moons);
    return copy;
  }

  public void removeMoon(Moon1 moon) {
    moons.remove(moon);
  }
}