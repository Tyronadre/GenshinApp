package util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import data.Artifact;
import data.ArtifactSet;
import data.ArtifactStat;
import data.ArtifactType;
import data.Character;
import data.Weapon;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GoodFileReader {
    private Map<String, Character> characters;
    private List<Artifact> artifacts;
    private List<Weapon> weapons;
    private File file;

    public GoodFileReader(String path) {
        characters = new HashMap<>();
        artifacts = new ArrayList<>();
        weapons = new ArrayList<>();
        file = new File(path);
        try {
            readFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void readFile() throws IOException {
        System.out.println("reading file...");

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(file);
        var validFile = root.has("format") && root.get("format").asText().equals("GOOD") && root.has("version") && root.get("version").asInt() == 2;
        if (!validFile) {
            throw new IllegalArgumentException("Invalid file format");
        }

        System.out.println("reading characters...");
        var charactersNode = root.get("characters");
        for (JsonNode characterNode : charactersNode) {
            var name = characterNode.get("key").asText();
            var level = characterNode.get("level").asInt();
            var constellation = characterNode.get("constellation").asInt();
            var ascension = characterNode.get("ascension").asInt();
            JsonNode talentNode = characterNode.get("talent");
            var talent1 = talentNode.get("auto").asInt();
            var talent2 = talentNode.get("skill").asInt();
            var talent3 = talentNode.get("burst").asInt();
            characters.put(name, new Character(name, level, constellation, ascension, talent1, talent2, talent3, null));
        }

        System.out.println("reading artifacts...");

        var artifactsNode = root.get("artifacts");
        for (JsonNode artifactNode : artifactsNode) {
            var set = ArtifactSet.fromJSON(artifactNode.get("setKey").asText());
            var type = ArtifactType.fromJSON(artifactNode.get("slotKey").asText());
            var rarity = artifactNode.get("rarity").asInt();
            var mainStat = ArtifactStat.fromJSON(artifactNode.get("mainStatKey").asText());
            var level = artifactNode.get("level").asInt();
            HashMap<ArtifactStat, Double> subStatMap = new HashMap<>();
            var subStatsNode = artifactNode.get("substats");
            for (JsonNode subStatNode : subStatsNode) {
                var subStat = ArtifactStat.fromJSON(subStatNode.get("key").asText());
                subStatMap.put(subStat, subStatNode.get("value").asDouble());
            }
            var character = artifactNode.get("location").asText();
            var artifact = new Artifact(type, set, mainStat, subStatMap, level, rarity);
            if (!character.isEmpty() && !character.equals("Traveler")) {
                characters.get(character).setArtifact(artifact);
            }
            artifact.setOwner(characters.get(character));
        }

        System.out.println("reading weapons...");

        var weaponsNode = root.get("weapons");
        for (JsonNode weaponNode : weaponsNode) {
            var name = weaponNode.get("key").asText();
            var level = weaponNode.get("level").asInt();
            var ascension = weaponNode.get("ascension").asInt();
            var refinement = weaponNode.get("refinement").asInt();
            var rarity = -1;
            var type = "not implemented yet";
            var weapon = new Weapon(name, level, ascension, refinement, type, rarity);
            weapons.add(weapon);
            var character = weaponNode.get("location").asText();
            if (!character.isEmpty() && !character.equals("Traveler")) {
                weapon.setCharacter(characters.get(character));
                characters.get(character).setWeapon(weapon);
            }
        }
        System.out.println("done");
    }

    public Map<String, Character> characters() {
        return characters;
    }

    public List<Artifact> artifacts() {
        return artifacts;
    }

    public List<Weapon> weapons() {
        return weapons;
    }
}
