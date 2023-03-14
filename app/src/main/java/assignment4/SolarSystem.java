package assignment4;

import java.util.List;
import java.util.ArrayList;

public class SolarSystem {
  private String name;
  private List<Star> stars;

  public SolarSystem(String name) {
      this.name = name;
      this.stars = new ArrayList<>();
  }

  public String getName() {
      return name;
  }

  public List<Star> getStars() {
      return stars;
  }

  public void addStar(Star star) {
      stars.add(star);
  }

  public void removeStar(Star star) {
      stars.remove(star);
  }
}