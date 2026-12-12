import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NexusEngineeringTest {

    @Test
    void warpEnergyIsNegative() throws InvalidInputException {
        assertTrue(NexusEngineering.calculateWarpEnergyRequirements(2.0, 100) < 0);
    }

    @Test
    void warpRejectsSublightSpeedAndBadRadius() {
        assertThrows(InvalidInputException.class, () -> NexusEngineering.calculateWarpEnergyRequirements(0.5, 100));
        assertThrows(InvalidInputException.class, () -> NexusEngineering.calculateWarpEnergyRequirements(2, 0));
    }

    @Test
    void zeroPointRejectsWeakContainmentField() {
        InvalidInputException ex = assertThrows(InvalidInputException.class,
                () -> NexusEngineering.extractZeroPointEnergy(1e10, 1));
        assertTrue(ex.getMessage().contains("VacuumDecayException"));
    }

    @Test
    void shkadovThrustIsPositiveAndValidatesCoverage() throws InvalidInputException {
        assertTrue(NexusEngineering.calculateStellarEngineThrust(3.828e26, 50) > 0);
        assertThrows(InvalidInputException.class, () -> NexusEngineering.calculateStellarEngineThrust(1e26, 100));
        assertThrows(InvalidInputException.class, () -> NexusEngineering.calculateStellarEngineThrust(0, 50));
    }
}
