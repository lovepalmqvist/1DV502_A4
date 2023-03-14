package assignment4;

import java.util.List;
import java.util.ArrayList;

public class Star {
  private String name;
  private double radius;
  private List<Planet> planets;

  public Star(String name, double radius) {
      this.name = name;
      this.radius = radius;
      this.planets = new ArrayList<>();
  }

  public String getName() {
      return name;
  }

  public double getRadius() {
      return radius;
  }

  public List<Planet> getPlanets() {
      return planets;
  }

  public void addPlanet(Planet planet) {
      planets.add(planet);
  }

  public void removePlanet(Planet planet) {
      planets.remove(planet);
  }
}
