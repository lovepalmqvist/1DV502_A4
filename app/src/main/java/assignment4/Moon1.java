package assignment4;

/**
 * The class Moon.
 */

public class Moon1 extends HeavenlyBody {
  private double avgOrbitRadiusInKm;

  /**
   * Constructor for Moon, checks orbits radius and sets it.
   */

  protected Moon1(String name, int avgRadiusInKm, double avgOrbitRadiusInKm) {
    super(name, avgRadiusInKm);
    if (avgOrbitRadiusInKm < 60) {
      throw new IllegalArgumentException("Minimum orbit radius of a Moon is 60km");
    }
    this.avgOrbitRadiusInKm = avgOrbitRadiusInKm;
  }

  protected void checkAvgRadiusInKm(int radius) {
    if (radius < 6 || radius > 10000) {
      throw new IllegalArgumentException(
        "Moon cannot be smaller than 6km and not larger than 10000km");
    }
  }

  public String toString() {
    return "    Moon: " + super.toString() + ", average orbit radius "
      + getAvgOrbitRadiusInKm() + "km\n";
  }

  public double getAvgOrbitRadiusInKm() {
    return avgOrbitRadiusInKm;
  }
}