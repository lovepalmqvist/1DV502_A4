package assignment4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/**
  * The App class.
  */


public class App {
  private ArrayList<Star1> stars = new ArrayList<>();

  /**
  * Reads data from solarsystems.data. Strongly inspired by chatGPT ngl.
  */

  public ArrayList<Star1> solarSystemReader() {
    try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(
        System.getProperty("user.dir") + "/src/main/java/assignment4/solarsystems.data"), StandardCharsets.UTF_8))) {
      String line;
      Star1 currentStar = null;
      Planet1 currentPlanet = null;
      while ((line = br.readLine()) != null) {
        int depth = getDepth(line);
        String[] parts = line.trim().split(":");
        String name = parts[0];
        int radius = 0;
        if (parts.length > 1) {
          radius = Integer.parseInt(parts[1]);
        }
        double distance = 0;
        if (parts.length > 2) {
          distance = Double.parseDouble(parts[2]);
        }
        //int radius = parts.length > 1 ? Integer.parseInt(parts[1]) : 0;
        //double distance = parts.length > 2 ? Double.parseDouble(parts[2]) : 0;
        if (depth == 0) {
          currentStar = new Star1(name, radius);
          stars.add(currentStar);
          currentPlanet = null;
        } else if (depth == 1) {
          currentPlanet = currentStar.addPlanet(name, radius, distance);
        } else if (depth == 2) {
          currentPlanet.addMoon(name, radius, distance);
        }
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
    ArrayList<Star1> copy = new ArrayList<>(stars);
    return copy;
  }

  /**
   * Used by solarSystemReader in order to get if object in file is star, planet or moon.
   */
    
  private int getDepth(String line) {
    int depth = 0;
    while (line.startsWith("-")) {
      depth++;
      line = line.substring(1);
    }
    return depth;
  }

  /**
   * Writes data to solarsystems.data.
   */

  public void saveSolarSystemToFile(ArrayList<Star1> stars) {
    try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(
        System.getProperty("user.dir") + "/src/main/java/assignment4/solarsystems.data"), StandardCharsets.UTF_8))) {
      for (Star1 star : stars) {
        bw.write(star.getName() + ":" + star.getAvgRadiusInKm());
        bw.newLine();
        for (Planet1 planet : star.getPlanets()) {
          bw.write(planet.getName() + ":" + planet.getAvgRadiusInKm() + ":"
              + planet.getAvgOrbitRadiusInKm());
          bw.newLine();
          for (Moon1 moon : planet.getMoons()) {
            bw.write(moon.getName() + ":" + moon.getAvgRadiusInKm() + ":"
                + moon.getAvgOrbitRadiusInKm());
            bw.newLine();
          }
        }
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
  

  /**
   * The App starting point.
   *
   * @param args Unused program arguments.
   */
  public static void main(String[] args) {
    UserInterface ui = new UserInterface();
    ui.menu();
  }
}