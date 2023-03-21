package assignment4;

import java.lang.Comparable;

/**
 * The class HeavenlyBody.
 */

public abstract class HeavenlyBody implements Comparable<HeavenlyBody> {
  
  private String name;
  private int avgRadiusInKm;

  protected HeavenlyBody(String name, int avgRadiusInKm) {
    setName(name);
    setAvgRadiusInKm(avgRadiusInKm);
  }

  public String getName() {
    return name;
  }

  private void setName(String newName) {
    if (newName == null || newName.isEmpty()) {
      throw new IllegalArgumentException("Name must not be null or empty");
    }
    this.name = newName;
  }

  public int getAvgRadiusInKm() {
    return avgRadiusInKm;
  }

  private void setAvgRadiusInKm(int radius) {
    checkAvgRadiusInKm(radius);
    this.avgRadiusInKm = radius;
  }

  protected abstract void checkAvgRadiusInKm(int radius);

  public String toString() {
    return name + ", average radius " + avgRadiusInKm + "km";
  }

  /**
   * The compare method who compares the radius of all Heavenly bodies.
   */

  public int compareTo(HeavenlyBody comp) {
    int cmp = Double.compare(this.getAvgRadiusInKm(), comp.getAvgRadiusInKm());
    return cmp;
  }

  public abstract double getAvgOrbitRadiusInKm();
}
