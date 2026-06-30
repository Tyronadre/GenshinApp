package data;

import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class Artifact {
    private ArtifactType type;
    private ArtifactSet set;
    private ArtifactStat mainStat;
    private Map<ArtifactStat, Double> subStats;
    private Integer level;
    private Integer rarity;
    private Character owner;

    public Artifact(ArtifactType type, ArtifactSet set, ArtifactStat mainStat, Map<ArtifactStat, Double> subStats, Integer level, Integer rarity) {
        this.type = type;
        this.set = set;
        this.mainStat = mainStat;
        this.subStats = subStats;
        this.level = level;
        this.rarity = rarity;
    }


    public ArtifactType type() {
        return type;
    }

    public void setType(ArtifactType type) {
        this.type = type;
    }

    public ArtifactSet set() {
        return set;
    }

    public void setSet(ArtifactSet set) {
        this.set = set;
    }

    public ArtifactStat mainStat() {
        return mainStat;
    }

    public void setMainStat(ArtifactStat mainStat) {
        this.mainStat = mainStat;
    }

    public Map<ArtifactStat, Double> subStats() {
        return subStats;
    }

    public void setSubStats(Map<ArtifactStat, Double> subStats) {
        this.subStats = subStats;
    }

    public Integer level() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Integer rarity() {
        return rarity;
    }

    public void setRarity(Integer rarity) {
        this.rarity = rarity;
    }

    public Character owner() {
        return owner;
    }

    public void setOwner(Character owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Artifact.class.getSimpleName() + "[", "]")
                .add("type=" + type)
                .add("set=" + set)
                .add("mainStat=" + mainStat)
                .add("subStats=" + subStats)
                .add("level=" + level)
                .add("rarity=" + rarity)
                .add("owner=" + owner)
                .toString();
    }
}
