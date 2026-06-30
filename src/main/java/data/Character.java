package data;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.awt.image.BufferedImage;
import java.util.EventListener;
import java.util.HashMap;
import java.util.Objects;

public final class Character {
    private final String name;
    private Integer level;
    private Integer constellation;
    private Integer ascension;
    private Integer talent1;
    private Integer talent2;
    private Integer talent3;
    private Weapon weapon;
    private HashMap<ArtifactType, Artifact> artifacts;
    private JsonNode json;
    private BufferedImage bgImage;
    private BufferedImage iconImage;
    private CharacterMaterials characterMaterials;

    public Character(String name, Integer level, Integer constellation, Integer ascension, Integer talent1, Integer talent2, Integer talent3, JsonNode jsonData) {
        this.name = name;
        this.level = level;
        this.constellation = constellation;
        this.ascension = ascension;
        this.talent1 = talent1;
        this.talent2 = talent2;
        this.talent3 = talent3;
        this.artifacts = new HashMap<>();
        this.json = jsonData;
        this.characterMaterials = new CharacterMaterials(this);
    }

    public String name() {
        return name;
    }

    public Integer level() {
        return level;
    }

    public void setLevel(Integer level) {
        if (level < 0 || (level > 90 && !(level == 100 || level == 95))) throw new IllegalArgumentException("Invalid level: " + level);

        this.level = level;

        onChange();
    }

    public Integer constellation() {
        return constellation;
    }

    public Integer ascension() {
        return ascension;
    }

    public Integer talent1() {
        return talent1;
    }

    public void setTalent1(Integer talent1) {
        if (talent1 > CharacterUtil.getMaxTalentLevel(ascension())) return;
        this.talent1 = talent1;

        onChange();
    }

    public Integer talent2() {
        return talent2;
    }

    public void setTalent2(Integer talent2) {
        if (talent2 > CharacterUtil.getMaxTalentLevel(ascension())) return;
        this.talent2 = talent2;

        onChange();
    }

    public Integer talent3() {
        return talent3;
    }

    public void setTalent3(Integer talent3) {
        if (talent3 > CharacterUtil.getMaxTalentLevel(ascension())) return;
        this.talent3 = talent3;

        onChange();
    }

    public Weapon weapon() {
        return weapon;
    }

    public Artifact artifact(ArtifactType type) {
        return artifacts.get(type);
    }

    public void setArtifact(Artifact artifact) {
        this.artifacts.put(artifact.type(), artifact);
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public JsonNode getJson() {
        return json;
    }

    public void setBGImage(BufferedImage image) {
        this.bgImage = image;
    }

    public BufferedImage getBGImage() {
        return this.bgImage;
    }

    public void setIconImage(BufferedImage image) {
        this.iconImage = image;
    }

    public BufferedImage getIconImage() {
        return this.iconImage;
    }

    public void ascend() {
        if (CharacterUtil.isAscensionLevel(level())) this.ascension++;

        if (this.ascension == 7) this.level = 95;
        if (this.ascension == 8) this.level = 100;

        onChange();
    }

    /**
     * Returns true eg if the char is level 80 and ascension level 5
     *
     * @return true if the character is ascended for the current levels, otherwise false
     */
    public boolean isAscended() {
        return !CharacterUtil.getMaxLevel(ascension()).equals(level());
    }

    private void onChange() {
        characterMaterials.calculateMaterials();
    }

    public CharacterMaterials characterMaterials() {
        return characterMaterials;
    }
}
