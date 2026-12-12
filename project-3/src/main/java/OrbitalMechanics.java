public class OrbitalMechanics {

    public static double calculateEscapeVelocity(double mass, double radius) throws InvalidInputException {
        if (mass <= 0 || radius <= 0) {
            throw new InvalidInputException("[OrbitalDecayException]: Маса та радіус тіла мають бути більшими за нуль!");
        }
        return Math.sqrt((2 * PhysicsConstants.G * mass) / radius);
    }

    public static double calculateOrbitalPeriod(double centralMass, double semiMajorAxis) throws InvalidInputException {
        if (centralMass <= 0 || semiMajorAxis <= 0) {
            throw new InvalidInputException("[KeplerWeepsException]: Велика піввісь та маса мають бути позитивними!");
        }
        double mu = PhysicsConstants.G * centralMass;
        return 2 * Math.PI * Math.sqrt(Math.pow(semiMajorAxis, 3) / mu);
    }

    public static double calculateVisVivaVelocity(double centralMass, double currentRadius, double semiMajorAxis) throws InvalidInputException {
        if (currentRadius <= 0 || semiMajorAxis <= 0) {
            throw new InvalidInputException("[CollisionTrajectoryException]: Радіус не може бути нульовим. Неминуче зіткнення!");
        }
        double mu = PhysicsConstants.G * centralMass;
        double expression = mu * ((2.0 / currentRadius) - (1.0 / semiMajorAxis));
        
        if (expression < 0) {
            throw new InvalidInputException("[HyperbolicUnboundException]: Енергія системи від'ємна для замкненої орбіти! Траєкторія є гіперболічною.");
        }
        
        double v = Math.sqrt(expression);
        if (Double.isNaN(v)) {
            throw new InvalidInputException("[EscapeTrajectoryException]: Об'єкт покинув орбіту!");
        }
        return v;
    }
}