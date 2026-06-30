package data;

public enum ArtifactType {
    FLOWER, PLUME, SANDS, GOBLET, CIRCLET;

    public static ArtifactType fromJSON(String value) {
        return switch (value) {
            case "flower" -> FLOWER;
            case "plume" -> PLUME;
            case "sands" -> SANDS;
            case "goblet" -> GOBLET;
            case "circlet" -> CIRCLET;
            default -> throw new IllegalStateException("Unexpected value: " + value);
        };
    }
}
