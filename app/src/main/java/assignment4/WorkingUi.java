// package assignment4;

// import java.nio.charset.StandardCharsets;
// import java.util.ArrayList;
// import java.util.Arrays;
// import java.util.Comparator;
// import java.util.InputMismatchException;
// import java.util.Scanner;

// /**
// * .
// */

// public class UserInterface {
//   App app = new App();
//   private ArrayList<Star1> stars = app.solarSystemReader();
//   private Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8.name());

//   /**
//    * .
//    */

//   public void menu() {
    
//     while (true) {
//       System.out.println("1. View all solar systems and make changes");
//       System.out.println("2. Quit");
//       System.out.print("Select an option: ");
    
//       String choice = scanner.nextLine();

//       switch (choice) {
//         case "1":
//           secondMenu();
//           break;
//         case "2":
//           app.saveSolarSystemToFile(stars);
//           System.exit(0);
//           break;
//         default:
//           System.out.println("Invalid choice. Please try again");
//       }
//     } 
//   }

//   /**
//    * .
//    */

//   public void secondMenu() {

//     for (int i = 0; i < stars.size(); i++) {
//       System.out.println((i + 1) + ". " + stars.get(i).getName());
//     }
//     System.out.print("Select which solar system to modify: ");
//     int choice;
//     try {
//       choice = scanner.nextInt();

//       if (choice < 1 || choice > stars.size()) {
//         System.out.println("Invalid choice. Please enter a number between 1 and " + stars.size()
//             + ".");
//         secondMenu();
//       } else {
//         Star1 selectedSystem = stars.get(choice - 1);

//         while (true) {
//           System.out.println("1. Add a new star");
//           System.out.println("2. Remove the star of the solar system");
//           System.out.println("3. Select a planet to modify");
//           System.out.println("4. Order the solar system hierarchically");
//           System.out.println("5. Order the solar system by size");
//           System.out.println("6. Order the solar system by orbital radius");
//           System.out.println("7. Quit");
//           System.out.print("Select an option: ");
        
//           scanner.nextLine();
//           String selection = scanner.nextLine();
  
//           switch (selection) {
//             case "1":
//               addStar1();
//               break;
//             case "2":
//               stars.remove(selectedSystem);
//               System.out.println("Star removed!");
//               menu();
//               break;
//             case "3":
//               thirdMenu(selectedSystem);
//               break;
//             case "4":
//               System.out.println(selectedSystem.toString());
//               menu();
//               break;
//             case "5":
//               HeavenlyBody[] heavenlyBodies = selectedSystem.getHeavenlyBodies();
//               Arrays.sort(heavenlyBodies);
//               for (HeavenlyBody bodies : heavenlyBodies) {
//                 printHeavenlyBodyRadius(bodies);
//               }
//               menu();
//               break;
//             case "6":
//               Comparator<HeavenlyBody> compareByOrbitRadius = Comparator.comparingDouble(
//                   HeavenlyBody::getAvgOrbitRadiusInKm);
//               ArrayList<HeavenlyBody> heavenlyBody = new ArrayList<>();
//               heavenlyBody.addAll(selectedSystem.getPlanets());
//               for (Planet1 planet : selectedSystem.getPlanets()) {
//                 heavenlyBody.addAll(planet.getMoons());
//               }
//               heavenlyBody.sort(compareByOrbitRadius);
//               for (HeavenlyBody bodies : heavenlyBody) {
//                 printHeavenlyBodyOradius(bodies);
//               }
//               menu();
//               break;
//             case "7":
//               app.saveSolarSystemToFile(stars);
//               System.exit(0);
//               break;
//             default:
//               System.out.println("Invalid choice. Please try again");
//           }
//         }
//       }
//     } catch (InputMismatchException e) {
//       System.out.println("Error: Input must be an integer.");
//       scanner.next();
//       secondMenu();
//     }
//   }

//   /**
//    * .
//    */

//   public void thirdMenu(Star1 selectedSystem) {
//     ArrayList<Planet1> planets = selectedSystem.getPlanets();
//     int counter = 1;
//     for (Planet1 planet : planets) {
//       System.out.println(counter + ". " + planet.getName());
//       counter++;
//     }

//     if (planets.size() == 0) {
//       while (true) {
//         System.out.println("This star does not have any planets!");
//         System.out.println("1. Add a planet to the solar system");
//         System.out.println("2. Quit");
//         System.out.print("Select an option: ");

//         String val = scanner.nextLine();

//         switch (val) {
//           case "1":
//             addPlanet1(selectedSystem);
//             break;
//           case "2":
//             app.saveSolarSystemToFile(stars);
//             System.exit(0);
//             break;
//           default:
//             System.out.println("Invalid choice. Please try again");
//         }
//       }
//     }

//     System.out.print("Choose a planet by entering its number: ");
//     int choice;
//     try {
//       choice = scanner.nextInt();

//       if (choice < 1 || choice > planets.size()) {
//         System.out.println("Invalid choice. Please enter a number between 1 and "
//             + planets.size() + ".");
//         thirdMenu(selectedSystem);
//       } else {
//         Planet1 chosenPlanet = planets.get(choice - 1);
//         System.out.println("You chose: " + chosenPlanet.getName());

//         while (true) {
//           System.out.println("1. Add a planet to the solarsystem");
//           System.out.println("2. Remove the chosen planet from the solarsystem.");
//           System.out.println("3. Select a moon from chosen planet to modify");
//           System.out.println("4. Quit");
//           System.out.print("Select an option: ");
  
//           scanner.nextLine();
//           String selection = scanner.nextLine();
  
//           switch (selection) {
//             case "1":
//               addPlanet1(selectedSystem);
//               break;
//             case "2":
//               selectedSystem.removePlanet(chosenPlanet);
//               System.out.println("Planet removed!");
//               menu();
//               break;
//             case "3":
//               fourthMenu(chosenPlanet);
//               break;
//             case "4":
//               app.saveSolarSystemToFile(stars);
//               System.exit(0);
//               break;
//             default:
//               System.out.println("Invalid choice. Please try again");
//           }
//         } 
//       }
//     } catch (InputMismatchException e) {
//       System.out.println("Error: Input must be an integer.");
//       scanner.next();
//       thirdMenu(selectedSystem);
//     }
//   }

//   /**
//    * .
//    */

//   public void fourthMenu(Planet1 chosenPlanet) {

//     ArrayList<Moon1> moons = chosenPlanet.getMoons();
//     int counter = 1;
//     for (Moon1 moon : moons) {
//       System.out.println(counter + ". " + moon.getName());
//       counter++;
//     }

//     if (moons.size() == 0) {
//       while (true) {
//         System.out.println("This planet does not have any moons!");
//         System.out.println("1. Add a moon to the solar system");
//         System.out.println("2. Quit");
//         System.out.print("Select an option: ");

//         String val = scanner.nextLine();

//         switch (val) {
//           case "1":
//             addMoon1(chosenPlanet);
//             break;
//           case "2":
//             app.saveSolarSystemToFile(stars);
//             System.exit(0);
//             break;
//           default:
//             System.out.println("Invalid choice. Please try again");
//         }
//       }
//     }

//     System.out.print("Choose a moon by entering its number: ");
//     int choice;
//     try {
//       choice = scanner.nextInt();

//       if (choice < 1 || choice > moons.size()) {
//         System.out.println("Invalid choice. Please enter a number between 1 and "
//             + moons.size() + ".");
//         fourthMenu(chosenPlanet);
//       } else {
//         Moon1 chosenMoon = moons.get(choice - 1);
//         System.out.println("You chose: " + chosenMoon.getName());
  
//         while (true) {
//           System.out.println("1. Add a Moon to the solarsystem");
//           System.out.println("2. Remove the chosen moon from the solarsystem.");
//           System.out.println("3. Quit");
//           System.out.print("Select an option: ");
  
//           scanner.nextLine();
//           String selection = scanner.nextLine();
  
//           switch (selection) {
//             case "1":
//               addMoon1(chosenPlanet);
//               break;
//             case "2":
//               chosenPlanet.removeMoon(chosenMoon);
//               System.out.println("Moon removed!");
//               menu();
//               break;
//             case "3":
//               app.saveSolarSystemToFile(stars);
//               System.exit(0);
//               break;
//             default:
//               System.out.println("Invalid choice. Please try again");
//           }
//         }
//       }
//     } catch (InputMismatchException e) {
//       System.out.println("Error: Input must be an integer.");
//       scanner.next();
//       fourthMenu(chosenPlanet);
//     }
//   }

//   /**
//    * .
//    */

//   public void addStar1() {
//     System.out.print("Please Enter the name of the new star: ");
//     final String name = scanner.nextLine();

//     System.out.print("Please Enter the radius of the new star in km: ");
//     int radius = scanner.nextInt();

//     scanner.nextLine();
//     Star1 newStar = new Star1(name, radius);
//     stars.add(newStar);

//     System.out.println("Star added!");
//     menu();
//   }

//   /**
//    * .
//    */

//   public void addPlanet1(Star1 selectedSystem) {
//     System.out.print("Please Enter the name of the new planet: ");
//     final String name = scanner.nextLine();

//     System.out.print("Please Enter the radius of the new planet in km: ");
//     int radius = scanner.nextInt();

//     scanner.nextLine();
//     System.out.print("Please Enter the orbit radius of the new planet in km: ");
//     double oradius = scanner.nextDouble();

//     selectedSystem.addPlanet("-" + name, radius, oradius);

//     scanner.nextLine();
//     System.out.println("Planet added!");
//     menu();
//   }

//   /**
//    * .
//    */

//   public void addMoon1(Planet1 chosenPlanet) {
//     System.out.print("Please Enter the name of the new moon: ");
//     final String name = scanner.nextLine();

//     System.out.print("Please Enter the radius of the new moon in km: ");
//     int radius = scanner.nextInt();

//     scanner.nextLine();
//     System.out.print("Please Enter the orbit radius of the new moon in km: ");
//     double oradius = scanner.nextDouble();

//     chosenPlanet.addMoon("--" + name, radius, oradius);

//     scanner.nextLine();
//     System.out.println("Moon added!");
//     menu();
//   }

//   /**
//    * .
//    */

//   public void printHeavenlyBodyRadius(HeavenlyBody bodies) {
//     System.out.println("Heavenly Body: " + bodies.getName() + ", average radius "
//         + bodies.getAvgRadiusInKm() + "km");
//   }

//   /**
//    * .
//    */

//   public void printHeavenlyBodyOradius(HeavenlyBody bodies) {
//     System.out.println("Heavenly Body: " + bodies.getName() + ", orbit radius "
//         + bodies.getAvgOrbitRadiusInKm() + "km");
//   }
// }
