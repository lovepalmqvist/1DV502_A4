package assignment4;

import java.util.List;
import java.util.ArrayList;

public class Planet {
  private String name;
  private double radius;
  private double orbitRadius;
  private List<Moon> moons;

  public Planet(String name, double radius, double orbitRadius) {
      this.name = name;
      this.radius = radius;
      this.orbitRadius = orbitRadius;
      this.moons = new ArrayList<>();
  }

  public String getName() {
      return name;
  }

  public double getRadius() {
      return radius;
  }

  public double getOrbitRadius() {
      return orbitRadius;
  }

  public List<Moon> getMoons() {
      return moons;
  }

  public void addMoon(Moon moon) {
      moons.add(moon);
  }

  public void removeMoon(Moon moon) {
      moons.remove(moon);
  }
}
