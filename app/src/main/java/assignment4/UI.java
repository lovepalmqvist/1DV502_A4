package assignment4;

import java.util.ArrayList;
import java.util.Scanner;

public class UI {
  ArrayList<Star1> stars = new ArrayList<>();
  private Scanner scanner = new Scanner(System.in);


  public void addStar() {

    assignment4.Star1 sun =
    new assignment4.Star1("Sun123", 700000);
    stars.add(sun);

    var mercury = sun.addPlanet("mercury", 2439, 57910000);
    mercury.addMoon("moon", 1137, 17370);

    var venus = sun.addPlanet("venus", 6052, 108200000);
    venus.addMoon("phobos", 12, 120);
    venus.addMoon("deimos", 6, 60);

    var uranus = sun.addPlanet("uranus", 25559, 2876679082L);
    uranus.addMoon("io", 1821, 18210);
    uranus.addMoon("europa", 1560, 15600);
    uranus.addMoon("ganymede", 2634, 26340);
    uranus.addMoon("callisto", 2410, 24100);

    var neptune = sun.addPlanet("neptune", 24764, 4498396441L);
    neptune.addMoon("mimas", 198, 1980);
    neptune.addMoon("enceladus", 252, 2520);
    neptune.addMoon("tethys", 533, 5330);
    neptune.addMoon("dione", 561, 5610);
    neptune.addMoon("rhea", 764, 7640);
    neptune.addMoon("titan", 2575, 25750);



    assignment4.Star1 sun1 =
    new assignment4.Star1("Sun", 696342);
    stars.add(sun1);

    var earth = sun1.addPlanet("earth", 6371, 63710);
    earth.addMoon("moon", 1737, 17370);

    var mars = sun1.addPlanet("mars", 3389, 33890);
    mars.addMoon("phobos", 12, 120);
    mars.addMoon("deimos", 6, 60);

    var jupiter = sun1.addPlanet("jupiter", 69911, 699110);
    jupiter.addMoon("io", 1821, 18210);
    jupiter.addMoon("europa", 1560, 15600);
    jupiter.addMoon("ganymede", 2634, 26340);
    jupiter.addMoon("callisto", 2410, 24100);

    var saturn = sun1.addPlanet("saturn", 58232, 582320);
    saturn.addMoon("mimas", 198, 1980);
    saturn.addMoon("enceladus", 252, 2520);
    saturn.addMoon("tethys", 533, 5330);
    saturn.addMoon("dione", 561, 5610);
    saturn.addMoon("rhea", 764, 7640);
    saturn.addMoon("titan", 2575, 25750);
  
  }

  public void menu() {
    
    while(true) {
      System.out.println("1. View all solar systems and make changes");
      System.out.println("2. Quit");
      System.out.print("Select an option: ");
    
      int choice = scanner.nextInt();

      switch(choice) {
        case 1:
          secondMenu();
          break;
        case 2:
          System.exit(0);
        default:
          System.out.println("Invalid choice. Please try again");
      }
    } 
  }

  public void secondMenu() {

    while(true) {
      for (int i = 0; i < stars.size(); i++) {
        System.out.println((i+1) + ". " + stars.get(i).getName());
      }
      System.out.print("Select which solar system to modify: ");
      int choice = scanner.nextInt();
      Star1 selectedSystem = stars.get(choice - 1);

      System.out.println(selectedSystem.toString());

      System.out.println("1. Remove the star of the solar system");
      System.out.println("2. Select a planet to modify");
      System.out.println("3. Go back");
      System.out.print("Select an option: ");
      int selection = scanner.nextInt();

      switch(selection) {
        case 1:
          // remove star
        case 2:
          // get list of planets and option to remove, add or watch moons (new function)
        case 3:
          // go back
      }
      
    }
  }
}
