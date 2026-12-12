public class Topology {
    public static double calculateMobiusTemporalShift(double u, double v) throws InvalidInputException {
        if (v == 0) throw new InvalidInputException("Зсув v не може бути 0!");
        return (1 + v * Math.cos(u / 2)) * Math.cos(u);
    }

    public static double calculateSphericalExcess(double angleA, double angleB, double angleC) throws InvalidInputException {
        double sum = angleA + angleB + angleC;
        if (sum <= 180) throw new InvalidInputException("[EuclidWeepsException]: Це плоский або гіперболічний простір!");
        return sum - 180;
    }
}