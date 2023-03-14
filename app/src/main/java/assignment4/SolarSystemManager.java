package assignment4;


import java.util.List;
import java.util.ArrayList;

public class SolarSystemManager {
  private List<SolarSystem> solarSystems;

  public SolarSystemManager() {
      this.solarSystems = new ArrayList<>();
  }

  public void addSolarSystem(SolarSystem solarSystem) {
      solarSystems.add(solarSystem);
  }

  public void removeSolarSystem(SolarSystem solarSystem) {
      solarSystems.remove(solarSystem);
  }

  public List<SolarSystem> getSolarSystems() {
      return solarSystems;
  }
}