package data;

import util.CharacterLoader;
import util.GoodFileReader;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DataManager {
    public static final DataManager INSTANCE = new DataManager();
    private final CharacterLoader characterLoader = CharacterLoader.INSTANCE;
    private static Map<String, Character> characterMap;

    private DataManager() {
        loadCharacters();

//        var data = new GoodFileReader("C:\\Users\\Henrik\\Downloads\\Inventory_KameraV1.3.11\\GenshinData\\genshinData_GOOD_2024_02_28_19_29.json");
//        characterMap = data.characters();
//        var weapons = data.weapons();
//        var artifacts = data.artifacts();
    }

    private void loadCharacters() {
        var chars = characterLoader.getStringListCharacters();
        if (chars == null) return;

        characterMap = new HashMap<>();
        for (var characterName : chars) {
            System.out.println("Loading character: " + characterName);
            try {
                characterMap.put(characterName, characterLoader.loadCharacter(characterName));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public Character getCharacter(String name) {
        if (characterMap.containsKey(name)) {
            return characterMap.get(name);
        } else return characterLoader.loadCharacter(name);
    }

    public BufferedImage getCharacterImage(Character character) {
        return null;
    }

    public List<Character> getCharacterList() {
        return new ArrayList<>(characterMap.values());
    }
}
