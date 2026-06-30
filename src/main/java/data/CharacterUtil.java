package data;

public class CharacterUtil {
    public static Integer getMaxLevel() {
        return 100;
    }

    public static Integer getMaxLevel(Integer ascension) {
        return switch (ascension) {
            case 0 -> 20;
            case 1 -> 40;
            case 2 -> 50;
            case 3 -> 60;
            case 4 -> 70;
            case 5 -> 80;
            case 6 -> 90;
            case 7 -> 95;
            case 8 -> 100;
            default -> throw new IllegalArgumentException("Invalid ascension level: " + ascension);
        };
    }

    public static Integer getMaxTalentLevel(Integer ascension) {
        return switch (ascension) {
            case 0, 1 -> 1;
            case 2 -> 2;
            case 3 -> 4;
            case 4 -> 6;
            case 5 -> 8;
            case 6, 7, 8 -> 10;
            default -> throw new IllegalArgumentException("Invalid ascension level: " + ascension);
        };
    }

    public static boolean isAscensionLevel(Integer level) {
        return level == 20 || level == 40 || level == 50 || level == 60 || level == 70 || level == 80 || level == 90 || level == 95;
    }

}
