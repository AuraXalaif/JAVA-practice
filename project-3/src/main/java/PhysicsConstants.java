public final class PhysicsConstants {
    private PhysicsConstants() {} // Запрет на создание экземпляра класса

    // --- ФУНДАМЕНТАЛЬНЫЕ ФИЗИЧЕСКИЕ КОНСТАНТЫ ---
    public static final double G = 6.67430e-11;              // Гравитационная постоянная (м³/(кг·с²))
    public static final double C = 299792458.0;              // Скорость света в вакууме (м/с)
    public static final double H_BAR = 1.054571817e-34;      // Приведенная постоянная Планка (Дж·с)
    public static final double K_B = 1.380649e-23;           // Постоянная Больцмана (Дж/К)
    public static final double PLANCK_LENGTH = 1.616255e-35; // Планковская длина (м)

    // --- АСТРОФИЗИЧЕСКИЕ И ОРБИТАЛЬНЫЕ КОНСТАНТЫ ---
    public static final double M_SOLAR = 1.98847e30;         // Масса Солнца (кг)
    public static final double R_SOLAR = 6.96342e8;          // Радиус Солнца (м)
    public static final double AU = 1.495978707e11;          // Астрономическая единица (м)
    public static final double VACUUM_ENERGY_DENSITY = 1e113; // Теоретическая плотность энергии вакуума (Дж/м³)
}