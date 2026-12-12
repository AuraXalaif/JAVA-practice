import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrbitalMechanicsTest {

    private static final double EARTH_MASS = 5.972e24;
    private static final double EARTH_RADIUS = 6.371e6;

    @Test
    void escapeVelocityOfEarth() throws InvalidInputException {
        double v = OrbitalMechanics.calculateEscapeVelocity(EARTH_MASS, EARTH_RADIUS);
        assertEquals(11186.0, v, 20.0);
    }

    @Test
    void orbitalPeriodOfEarthAroundSunIsAboutOneYear() throws InvalidInputException {
        double t = OrbitalMechanics.calculateOrbitalPeriod(PhysicsConstants.M_SOLAR, PhysicsConstants.AU);
        assertEquals(3.156e7, t, 1.5e5);
    }

    @Test
    void visVivaOnCircularOrbitEqualsCircularSpeed() throws InvalidInputException {
        double v = OrbitalMechanics.calculateVisVivaVelocity(PhysicsConstants.M_SOLAR, PhysicsConstants.AU, PhysicsConstants.AU);
        assertEquals(29780.0, v, 100.0);
    }

    @Test
    void invalidParametersThrow() {
        assertThrows(InvalidInputException.class, () -> OrbitalMechanics.calculateEscapeVelocity(0, 1));
        assertThrows(InvalidInputException.class, () -> OrbitalMechanics.calculateOrbitalPeriod(1, -5));
        assertThrows(InvalidInputException.class, () -> OrbitalMechanics.calculateVisVivaVelocity(1, 0, 1));
    }
}
