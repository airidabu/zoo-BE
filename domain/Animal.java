public record Animal(int id,
                     String name,
                     int age,
                     Gender gender,
                     HealthStatus healthStatus,
                     int speciesId,
                     int enclosureId
) {
    public enum Gender {
        MALE,
        FEMALE
    }

    public enum HealthStatus {
        HEALTHY,
        SICK,
        QUARANTINE
    }
}
