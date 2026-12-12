public class QuantumPhysics {

    public static double calculateSchwarzschildRadius(double mass) throws InvalidInputException {
        if (mass <= 0) throw new InvalidInputException("Маса повинна бути > 0!");
        return (2 * PhysicsConstants.G * mass) / (PhysicsConstants.C * PhysicsConstants.C);
    }
    
    public static double calculateHiggsPotential(double phi, double lambda) throws InvalidInputException {
        if (lambda <= 0) throw new InvalidInputException("lambda <= 0 викликає розпад вакууму!");
        return lambda * Math.pow(phi, 4);
    }

    public static double calculateTimeDilation(double t0, double mass, double radius) throws InvalidInputException {
        double rs = (2 * PhysicsConstants.G * mass) / (PhysicsConstants.C * PhysicsConstants.C);
        if (radius <= rs) throw new InvalidInputException("[SpaghettificationException]: Радіус орбіти менший за горизонт подій!");
        return t0 / Math.sqrt(1 - (rs / radius));
    }

    public static double calculateHawkingTemperature(double mass) throws InvalidInputException {
        if (mass <= 0) throw new InvalidInputException("[QuantumEvaporationException]: Маса не може бути нульовою!");
        if (mass < 1e-8) throw new InvalidInputException("[QuantumEvaporationException]: Маса занадто мала. Миттєвий вибух!");
        return (PhysicsConstants.H_BAR * Math.pow(PhysicsConstants.C, 3)) / (8 * Math.PI * PhysicsConstants.G * mass * PhysicsConstants.K_B);
    }

    public static String checkPlanckLimit(double length) throws InvalidInputException {
        if (length < PhysicsConstants.PLANCK_LENGTH) throw new InvalidInputException("[RealityFractureException]: Значення менше за Планківську довжину!");
        return "Тканина простору-часу стабільна.";
    }

    public static double calculateRelativisticMass(double restMass, double velocity) throws InvalidInputException {
        if (velocity >= PhysicsConstants.C) throw new InvalidInputException("[CausalityViolationException]: Швидкість перевищує світлову!");
        return restMass / Math.sqrt(1 - Math.pow(velocity / PhysicsConstants.C, 2));
    }

    public static double calculateHeisenbergUncertainty(double deltaX) throws InvalidInputException {
        if (deltaX <= 0) throw new InvalidInputException("Помилка: Невизначеність координати має бути > 0!");
        return PhysicsConstants.H_BAR / (2 * deltaX);
    }
}