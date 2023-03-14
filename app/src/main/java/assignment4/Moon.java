package assignment4;

public class Moon {
  private String name;
  private double radius;
  private double orbitRadius;

  public Moon(String name, double radius, double orbitRadius) {
      this.name = name;
      this.radius = radius;
      this.orbitRadius = orbitRadius;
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
}
