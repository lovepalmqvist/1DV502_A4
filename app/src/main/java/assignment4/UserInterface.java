package assignment4;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
* The class UserInterface.
*/

public class UserInterface {
  App app = new App();
  private ArrayList<Star1> stars = app.solarSystemReader();
  private Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8.name());
  private boolean running;

  public UserInterface() {
    running = true;
  }

  /**
   * Menu, the method where the beginning of my UI.
   */

  public void menu() {
    
    while (running) {
      System.out.println("1. View all solar systems and make changes");
      System.out.println("2. Quit");
      System.out.print("Select an option: ");
    
      String choice = scanner.nextLine();

      switch (choice) {
        case "1":
          secondMenu();
          break;
        case "2":
          app.saveSolarSystemToFile(stars);
          running = false;
          break;
        default:
          System.out.println("Invalid choice. Please try again");
      }
    } 
  }

  /**
   * User gets to choose which solar system to view, and can there after make choices based on what they want to do.
   */

  private void secondMenu() {

    for (int i = 0; i < stars.size(); i++) {
      System.out.println((i + 1) + ". " + stars.get(i).getName());
    }

    if (stars.size() == 0) {
      while (running) {
        System.out.println("There doesn't exist any stars!");
        System.out.println("1. Add a star");
        System.out.println("2. Quit");
        System.out.print("Select an option: ");

        String val = scanner.nextLine();

        switch (val) {
          case "1":
            addStar1();
            break;
          case "2":
            app.saveSolarSystemToFile(stars);
            running = false;
            break;
          default:
            System.out.println("Invalid choice. Please try again");
        }
      }
    }

    System.out.print("Select which solar system to modify: ");
    int choice;
    try {
      choice = scanner.nextInt();

      if (choice < 1 || choice > stars.size()) {
        System.out.println("Invalid choice. Please enter a number between 1 and " + stars.size() + ".");
        secondMenu();
      } else {
        Star1 selectedSystem = stars.get(choice - 1);

        while (running) {
          System.out.println("1. Add a new star");
          System.out.println("2. Remove the star of the solar system");
          System.out.println("3. Select a planet to modify");
          System.out.println("4. Order the solar system hierarchically");
          System.out.println("5. Order the solar system by size");
          System.out.println("6. Order the solar system by orbital radius");
          System.out.println("7. Quit");
          System.out.print("Select an option: ");
        
          scanner.nextLine();
          String selection = scanner.nextLine();
  
          switch (selection) {
            case "1":
              addStar1();
              break;
            case "2":
              stars.remove(selectedSystem);
              System.out.println("Star removed!");
              menu();
              break;
            case "3":
              thirdMenu(selectedSystem);
              break;
            case "4":
              System.out.println(selectedSystem.toString());
              menu();
              break;
            case "5":
              HeavenlyBody[] heavenlyBodies = selectedSystem.getHeavenlyBodies();
              Arrays.sort(heavenlyBodies);
              for (HeavenlyBody bodies : heavenlyBodies) {
                printHeavenlyBodyRadius(bodies);
              }
              menu();
              break;
            case "6":
              Comparator<HeavenlyBody> compareByOrbitRadius = Comparator.comparingDouble(
                  HeavenlyBody::getAvgOrbitRadiusInKm);
              ArrayList<HeavenlyBody> heavenlyBody = new ArrayList<>();
              heavenlyBody.addAll(selectedSystem.getPlanets());
              for (Planet1 planet : selectedSystem.getPlanets()) {
                heavenlyBody.addAll(planet.getMoons());
              }
              heavenlyBody.sort(compareByOrbitRadius);
              for (HeavenlyBody bodies : heavenlyBody) {
                printHeavenlyBodyOradius(bodies);
              }
              menu();
              break;
            case "7":
              app.saveSolarSystemToFile(stars);
              running = false;
              break;
            default:
              System.out.println("Invalid choice. Please try again");
          }
        }
      }
    } catch (InputMismatchException e) {
      System.out.println("Error: Input must be an integer.");
      scanner.next();
      secondMenu();
    }
  }

  /**
   * User gets option to choose which planet of the chosen solar system to modify, or add a new one.
   */

  private void thirdMenu(Star1 selectedSystem) {
    ArrayList<Planet1> planets = selectedSystem.getPlanets();
    int counter = 1;
    for (Planet1 planet : planets) {
      System.out.println(counter + ". " + planet.getName());
      counter++;
    }

    if (planets.size() == 0) {
      while (running) {
        System.out.println("This star does not have any planets!");
        System.out.println("1. Add a planet to the solar system");
        System.out.println("2. Quit");
        System.out.print("Select an option: ");

        String val = scanner.nextLine();

        switch (val) {
          case "1":
            addPlanet1(selectedSystem);
            break;
          case "2":
            app.saveSolarSystemToFile(stars);
            running = false;
            break;
          default:
            System.out.println("Invalid choice. Please try again");
        }
      }
    }

    System.out.print("Choose a planet by entering its number: ");
    int choice;
    try {
      choice = scanner.nextInt();

      if (choice < 1 || choice > planets.size()) {
        System.out.println("Invalid choice. Please enter a number between 1 and "
            + planets.size() + ".");
        thirdMenu(selectedSystem);
      } else {
        Planet1 chosenPlanet = planets.get(choice - 1);
        System.out.println("You chose: " + chosenPlanet.getName());

        while (running) {
          System.out.println("1. Add a planet to the solar system");
          System.out.println("2. Remove the chosen planet from the solar system.");
          System.out.println("3. Select a moon from chosen planet to modify");
          System.out.println("4. Quit");
          System.out.print("Select an option: ");
  
          scanner.nextLine();
          String selection = scanner.nextLine();
  
          switch (selection) {
            case "1":
              addPlanet1(selectedSystem);
              break;
            case "2":
              selectedSystem.removePlanet(chosenPlanet);
              System.out.println("Planet removed!");
              menu();
              break;
            case "3":
              fourthMenu(chosenPlanet);
              break;
            case "4":
              app.saveSolarSystemToFile(stars);
              running = false;
              break;
            default:
              System.out.println("Invalid choice. Please try again");
          }
        } 
      }
    } catch (InputMismatchException e) {
      System.out.println("Error: Input must be an integer.");
      scanner.next();
      thirdMenu(selectedSystem);
    }
  }

  /**
   * User gets option to choose which moon of the chosen planet to modify, or add a new one.
   */

  private void fourthMenu(Planet1 chosenPlanet) {

    ArrayList<Moon1> moons = chosenPlanet.getMoons();
    int counter = 1;
    for (Moon1 moon : moons) {
      System.out.println(counter + ". " + moon.getName());
      counter++;
    }

    if (moons.size() == 0) {
      while (running) {
        System.out.println("This planet does not have any moons!");
        System.out.println("1. Add a moon to the solar system");
        System.out.println("2. Quit");
        System.out.print("Select an option: ");

        String val = scanner.nextLine();

        switch (val) {
          case "1":
            addMoon1(chosenPlanet);
            break;
          case "2":
            app.saveSolarSystemToFile(stars);
            running = false;
            break;
          default:
            System.out.println("Invalid choice. Please try again");
        }
      }
    }

    System.out.print("Choose a moon by entering its number: ");
    int choice;
    try {
      choice = scanner.nextInt();

      if (choice < 1 || choice > moons.size()) {
        System.out.println("Invalid choice. Please enter a number between 1 and "
            + moons.size() + ".");
        fourthMenu(chosenPlanet);
      } else {
        Moon1 chosenMoon = moons.get(choice - 1);
        System.out.println("You chose: " + chosenMoon.getName());
  
        while (running) {
          System.out.println("1. Add a Moon to the solar system");
          System.out.println("2. Remove the chosen moon from the solar system.");
          System.out.println("3. Quit");
          System.out.print("Select an option: ");
  
          scanner.nextLine();
          String selection = scanner.nextLine();
  
          switch (selection) {
            case "1":
              addMoon1(chosenPlanet);
              break;
            case "2":
              chosenPlanet.removeMoon(chosenMoon);
              System.out.println("Moon removed!");
              menu();
              break;
            case "3":
              app.saveSolarSystemToFile(stars);
              running = false;
              break;
            default:
              System.out.println("Invalid choice. Please try again");
          }
        }
      }
    } catch (InputMismatchException e) {
      System.out.println("Error: Input must be an integer.");
      scanner.next();
      fourthMenu(chosenPlanet);
    }
  }

  /**
   * Method which adds a new star and by doing so a new solar system.
   */

  private void addStar1() {
    System.out.print("Please Enter the name of the new star: ");
    final String name = scanner.nextLine();

    System.out.print("Please Enter the radius of the new star in km"
        + " (Star cannot be smaller than 16700km and not larger than 2000000km): ");
    int radius = scanner.nextInt();

    scanner.nextLine();
    Star1 newStar = new Star1(name, radius);
    stars.add(newStar);

    System.out.println("Star added!");
    menu();
  }

  /**
   * Method which adds a new planet to the chosen star.
   */

  private void addPlanet1(Star1 selectedSystem) {
    System.out.print("Please Enter the name of the new planet: ");
    final String name = scanner.nextLine();

    System.out.print("Please Enter the radius of the new planet in km"
        + " (Planet cannot be smaller than 2000km and not larger than 200000km): ");
    int radius = scanner.nextInt();

    scanner.nextLine();
    System.out.print("Please Enter the orbit radius of the new planet in km"
        + " (Minimum orbit radius of a Planet is 18000km): ");
    double oradius = scanner.nextDouble();

    selectedSystem.addPlanet("-" + name, radius, oradius);

    scanner.nextLine();
    System.out.println("Planet added!");
    menu();
  }

  /**
   * Method which adds a new moon to the chosen planet.
   */

  private void addMoon1(Planet1 chosenPlanet) {
    System.out.print("Please Enter the name of the new moon: ");
    final String name = scanner.nextLine();

    System.out.print("Please Enter the radius of the new moon in km"
        + " (Moon can't be smaller than 6km and not larger than 10000km."
        + " Moon also can't be larger than half the planet's radius): ");
    int radius = scanner.nextInt();

    scanner.nextLine();
    System.out.print("Please Enter the orbit radius of the new moon in km (Minimum orbit radius of a Moon is 60km): ");
    double oradius = scanner.nextDouble();

    chosenPlanet.addMoon("--" + name, radius, oradius);

    scanner.nextLine();
    System.out.println("Moon added!");
    menu();
  }

  /**
   * Prints the radius of heavenly bodies. Used if user chooses to order solar system by radius.
   */

  private void printHeavenlyBodyRadius(HeavenlyBody bodies) {
    System.out.println("Heavenly Body: " + bodies.getName() + ", average radius "
        + bodies.getAvgRadiusInKm() + "km");
  }

  /**
   * Prints the orbit radius of heavenly boides. Used if user chooses to order solar system by orbits radius.
   */

  private void printHeavenlyBodyOradius(HeavenlyBody bodies) {
    System.out.println("Heavenly Body: " + bodies.getName() + ", orbit radius "
        + bodies.getAvgOrbitRadiusInKm() + "km");
  }
}
