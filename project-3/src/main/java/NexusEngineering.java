public class NexusEngineering {

    public static double calculateWarpEnergyRequirements(double lightSpeedMultiplier, double bubbleRadius) throws InvalidInputException {
        if (lightSpeedMultiplier <= 1) {
            throw new InvalidInputException("[SublightScrubException]: Це варп-двигун, швидкість має бути більшою за 1c!");
        }
        if (bubbleRadius <= 0) {
            throw new InvalidInputException("[BubbleCollapseException]: Радіус варп-бульбашки має бути більшим за нуль!");
        }
        // Розрахунок екзотичної (негативної) енергії
        return -1.0 * Math.pow(lightSpeedMultiplier, 2) * bubbleRadius * 1e27; 
    }

    public static double extractZeroPointEnergy(double containmentFieldTension, double vacuumVolume) throws InvalidInputException {
        if (containmentFieldTension < 1e15) {
            throw new InvalidInputException("[VacuumDecayException]: Слабке поле утримання! Ви спровокували колапс хибного вакууму. Всесвіт стирається зі швидкістю світла.");
        }
        if (vacuumVolume <= 0) {
            throw new InvalidInputException("[ZeroVolumeException]: Об'єм вакуумної камери має бути додатним!");
        }
        return vacuumVolume * PhysicsConstants.VACUUM_ENERGY_DENSITY; 
    }

    public static double calculateStellarEngineThrust(double starLuminosity, double mirrorCoveragePercent) throws InvalidInputException {
        if (starLuminosity <= 0) {
            throw new InvalidInputException("[DeadStarException]: Світність зорі має бути більшою за нуль!");
        }
        if (mirrorCoveragePercent <= 0 || mirrorCoveragePercent >= 100) {
            throw new InvalidInputException("[AstroEngineeringException]: Покриття дзеркалами має бути від 1% до 99%, інакше зоря згорить або система розвалиться.");
        }
        // Тиск випромінювання створює тягу
        return (starLuminosity * (mirrorCoveragePercent / 100.0)) / PhysicsConstants.C;
    }
}