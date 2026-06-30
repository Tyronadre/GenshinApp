package data;

public enum ArtifactStat {
    HP, ATK, DEF, HP_PERCENT, ATK_PERCENT, DEF_PERCENT, CRIT_RATE, CRIT_DMG, ELEMENTAL_MASTERY, ENERGY_RECHARGE, HEALING_BONUS, PYRO_DMG_BONUS, HYDRO_DMG_BONUS, DENDRO_DMG_BONUS, ELECTRO_DMG_BONUS, ANEMO_DMG_BONUS, CRYO_DMG_BONUS, GEO_DMG_BONUS, PHYSICAL_DMG_BONUS;

    public static ArtifactStat fromJSON(String value) {
        return switch (value) {
            case "hp" -> HP;
            case "atk" -> ATK;
            case "def" -> DEF;
            case "hp_" -> HP_PERCENT;
            case "atk_" -> ATK_PERCENT;
            case "def_" -> DEF_PERCENT;
            case "critRate_" -> CRIT_RATE;
            case "critDMG_" -> CRIT_DMG;
            case "eleMas" -> ELEMENTAL_MASTERY;
            case "enerRech_" -> ENERGY_RECHARGE;
            case "heal_" -> HEALING_BONUS;
            case "pyro_dmg_" -> PYRO_DMG_BONUS;
            case "hydro_dmg_" -> HYDRO_DMG_BONUS;
            case "dendro_dmg_" -> DENDRO_DMG_BONUS;
            case "electro_dmg_" -> ELECTRO_DMG_BONUS;
            case "anemo_dmg_" -> ANEMO_DMG_BONUS;
            case "cryo_dmg_" -> CRYO_DMG_BONUS;
            case "geo_dmg_" -> GEO_DMG_BONUS;
            case "physical_dmg_" -> PHYSICAL_DMG_BONUS;
            default -> throw new IllegalStateException("Unexpected value: " + value);
        };
    }
}
