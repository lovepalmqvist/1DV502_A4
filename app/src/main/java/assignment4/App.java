package assignment4;


public class App {

  public void orderInHeaven() {

    assignment4.Star1 sun =
    new assignment4.Star1("Sun", 696342);

    var earth = sun.addPlanet("earth", 6371, 63710);
    earth.addMoon("moon", 1737, 17370);

    var mars = sun.addPlanet("mars", 3389, 33890);
    mars.addMoon("phobos", 12, 120);
    mars.addMoon("deimos", 6, 60);

    var jupiter = sun.addPlanet("jupiter", 69911, 699110);
    jupiter.addMoon("io", 1821, 18210);
    jupiter.addMoon("europa", 1560, 15600);
    jupiter.addMoon("ganymede", 2634, 26340);
    jupiter.addMoon("callisto", 2410, 24100);

    var saturn = sun.addPlanet("saturn", 58232, 582320);
    saturn.addMoon("mimas", 198, 1980);
    saturn.addMoon("enceladus", 252, 2520);
    saturn.addMoon("tethys", 533, 5330);
    saturn.addMoon("dione", 561, 5610);
    saturn.addMoon("rhea", 764, 7640);
    saturn.addMoon("titan", 2575, 25750);

    System.out.println(sun.toString());

  }

  public void newsolar() {
    assignment4.Star1 sun =
    new assignment4.Star1("Sun123", 700000);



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

    System.out.println();
    
    }



  /**
   * The App starting point.
   *
   * @param args Unused program arguments.
   */
  public static void main(String[] args) {
    App theApp = new App();
    //theApp.orderInHeaven();
    //theApp.newsolar();
    UI ui = new UI();
    ui.addStar();
    ui.menu();
  }
}
