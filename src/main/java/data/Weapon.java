package data;

import java.util.Objects;

public final class Weapon {
    private final String name;
    private final Integer level;
    private final Integer ascension;
    private final Integer refinement;
    private final String type;
    private final Integer rarity;
    private Character owner;

    public Weapon(
            String name,
            Integer level,
            Integer ascension,
            Integer refinement,
            String type,
            Integer rarity
    ) {
        this.name = name;
        this.level = level;
        this.ascension = ascension;
        this.refinement = refinement;
        this.type = type;
        this.rarity = rarity;
    }

    public String name() {
        return name;
    }

    public Integer level() {
        return level;
    }

    public Integer ascension() {
        return ascension;
    }

    public Integer refinement() {
        return refinement;
    }

    public String type() {
        return type;
    }

    public Integer rarity() {
        return rarity;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (Weapon) obj;
        return Objects.equals(this.name, that.name) &&
                Objects.equals(this.level, that.level) &&
                Objects.equals(this.ascension, that.ascension) &&
                Objects.equals(this.refinement, that.refinement) &&
                Objects.equals(this.type, that.type) &&
                Objects.equals(this.rarity, that.rarity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, level, ascension, refinement, type, rarity);
    }

    @Override
    public String toString() {
        return "Weapon[" +
                "name=" + name + ", " +
                "level=" + level + ", " +
                "ascension=" + ascension + ", " +
                "refinement=" + refinement + ", " +
                "type=" + type + ", " +
                "rarity=" + rarity + ']';
    }

    public void setCharacter(Character character) {
        owner = character;
    }
}
