/*
 * Q12. Package Sun with Stars and Planet
 * Question: Create package Sun and define two classes within it: Stars and Planet. These classes should have self-explanatory methods. Then create another class Satellite and call all the methods present in package Sun and its classes.
 */

// Save Satellite.java outside the Sun folder
import Sun.Stars;
import Sun.Planet;

class Satellite {
    public static void main(String[] args) {
        Stars s = new Stars();
        Planet p = new Planet();

        s.showStars();
        p.showPlanet();
        System.out.println("A satellite revolves around a planet.");
    }
}
