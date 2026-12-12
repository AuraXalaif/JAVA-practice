import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantumPhysicsTest {

    @Test
    void schwarzschildRadiusOfSun() throws InvalidInputException {
        double rs = QuantumPhysics.calculateSchwarzschildRadius(PhysicsConstants.M_SOLAR);
        assertEquals(2953.0, rs, 5.0); // приблизно 2,95 км
    }

    @Test
    void schwarzschildRejectsNonPositiveMass() {
        assertThrows(InvalidInputException.class, () -> QuantumPhysics.calculateSchwarzschildRadius(0));
        assertThrows(InvalidInputException.class, () -> QuantumPhysics.calculateSchwarzschildRadius(-1));
    }

    @Test
    void relativisticMassCannotReachSpeedOfLight() {
        assertThrows(InvalidInputException.class,
                () -> QuantumPhysics.calculateRelativisticMass(1, PhysicsConstants.C));
    }

    @Test
    void timeDilationBelowEventHorizonThrows() {
        assertThrows(InvalidInputException.class,
                () -> QuantumPhysics.calculateTimeDilation(1, PhysicsConstants.M_SOLAR, 1000));
    }

    @Test
    void hawkingTemperatureOfSunIsTiny() throws InvalidInputException {
        double t = QuantumPhysics.calculateHawkingTemperature(PhysicsConstants.M_SOLAR);
        assertEquals(6.17e-8, t, 1e-9);
    }

    @Test
    void higgsPotentialRejectsNonPositiveLambda() {
        assertThrows(InvalidInputException.class, () -> QuantumPhysics.calculateHiggsPotential(1, 0));
    }
}
