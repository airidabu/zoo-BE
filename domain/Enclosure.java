public record Enclosure(int id,
                        String name,
                        EnclosureType enclosureType,
                        int capacity
) {
    public enum EnclosureType {
        OUTDOOR,
        INDOOR,
        AQUARIUM
    }
}
