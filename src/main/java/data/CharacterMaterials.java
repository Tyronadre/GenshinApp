package data;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CharacterMaterials {
    private final Character character;
    private final JsonNode talentCost;
    private final JsonNode characterCost;
    private final Map<Material, Integer> materialMap;

    public CharacterMaterials(Character character) {
        this.character = character;
        if (character.getJson().has("talents")) this.talentCost = character.getJson().get("talents").get("costs");
        else this.talentCost = null;
        this.characterCost = character.getJson().get("costs");

        this.materialMap = new HashMap<>();
        calculateMaterials();
    }

    public Map<Material, Integer> requiredMaterials() {
        return materialMap;
    }

    public Integer requiredMaterials(Material material) {
        return materialMap.get(material);
    }

    void calculateMaterials() {
        materialMap.clear();
        calculateTalentMaterials(character.talent1(), 10);
        calculateTalentMaterials(character.talent2(), 10);
        calculateTalentMaterials(character.talent3(), 10);
        calculateLevelMaterials(character.ascension(), character.level(), 8,90);
    }

    private void calculateLevelMaterials(int currentAscension, Integer currentLevel, Integer maxAscension, Integer maxLevel) {
        if (characterCost == null) return;
        if (currentLevel < 1 || maxLevel > 90 || currentLevel >= maxLevel) return;

        List<JsonNode> collectedCosts = new ArrayList<>();

        for (int ascension = currentAscension + 1; ascension <= maxAscension; ascension++) {
            JsonNode node = characterCost.get("ascend" + ascension);
            if (node != null) collectedCosts.add(node);
        }

        for (var costForAscend : collectedCosts)
            for (var cost : costForAscend)
                addMaterialNeeded(Material.get(cost.get("id").asInt(), cost.get("name").asText()), cost.get("count").asInt());


        var xp = xpNeeded(currentLevel, 90);
        addMaterialNeeded(Material.get(0, "CharacterXP"), xp);
        addMaterialNeeded(Material.get(202, "Mora"), moraForXP(xp));
    }

    private void addMaterialNeeded(Material material, Integer amount) {
        materialMap.computeIfPresent(material, (k, v) -> v + amount);
        materialMap.computeIfAbsent(material, m -> amount);
    }

    private void calculateTalentMaterials(int currentLevel, int maxLevel) {
        if (talentCost == null) return;
        if (currentLevel < 1 || maxLevel > 10 || currentLevel >= maxLevel) return;

        List<JsonNode> collectedCosts = new ArrayList<>();

        for (int lvl = currentLevel + 1; lvl <= maxLevel; lvl++) {
            JsonNode costNode = talentCost.get("lvl" + lvl);
            if (costNode != null) collectedCosts.add(costNode);
        }

        for (JsonNode costForLevel : collectedCosts)
            for (JsonNode cost : costForLevel)
                addMaterialNeeded(Material.get(cost.get("id").asInt(), cost.get("name").asText()), cost.get("count").asInt());


    }

    private static final int[] xpConstants = new int[]{1000, 1325, 1700, 2150, 2625, 3150, 3725, 4350, 5000, 5700, 6450, 7225, 8050, 8925, 9825, 10750, 11725, 12725, 13775, 14875, 16800, 18000, 19250, 20550, 21875, 23250, 24650, 26100, 27575, 29100, 30650, 32250, 33875, 35550, 37250, 38975, 40750, 42575, 44425, 46300, 50625, 52700, 54775, 56900, 59075, 61275, 63525, 65800, 68125, 70475, 76500, 79050, 81650, 84275, 86950, 89650, 92400, 95175, 98000, 100875, 108950, 112050, 115175, 118325, 121525, 124775, 128075, 131400, 134775, 138175, 148700, 152375, 156075, 159825, 163600, 167425, 171300, 175225, 179175, 183175, 216225, 243025, 273100, 306800, 344600, 386950, 434425, 487625, 547200};

    private static Integer xpNeeded(int fromLevel, int toLevel) {
        if (fromLevel > toLevel || fromLevel < 0 || toLevel > 90) throw new IllegalArgumentException();
        var xpNeeded = 0;
        for (var i = fromLevel - 1; i < toLevel - 1; i++) {
            xpNeeded += xpConstants[i];
        }
        return xpNeeded;
    }

    private static Integer moraForXP(int xp) {
        return xp / 5;
    }
}
