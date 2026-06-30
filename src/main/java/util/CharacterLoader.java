package util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import data.Character;
import okhttp3.OkHttpClient;
import okhttp3.Request;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class CharacterLoader {
    public static final CharacterLoader INSTANCE = new CharacterLoader();

    static OkHttpClient client = new OkHttpClient();
    static ObjectMapper mapper = new ObjectMapper();
    static String basePath = "GenshinApp/src/main/resources/data/characters/";
    static String apiURL = "https://genshin-db-api.vercel.app/api/v5/";

    private JsonNode backgrounds;
    private JsonNode icons;

    private CharacterLoader() {
        try {
            File backgroundsFile = new File(basePath + "background/list.json");
            if (backgroundsFile.exists()) {
                backgrounds = mapper.readTree(backgroundsFile);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            File iconFile = new File(basePath + "icons/list.json");
            if (iconFile.exists()) {
                backgrounds = mapper.readTree(iconFile);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<String> getStringListCharacters() {
        var charList = new File(basePath + "char_list.json");
        if (!charList.exists()) {
            try {
                charList.createNewFile();
                return null;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        try {
            return mapper.readerFor(new TypeReference<List<String>>() {
            }).readValue(charList.toURI().toURL());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Character loadCharacter(String name) {
        var json = getCharacterJSON(name);
        if (json == null) return null;

        var c = new Character(json.get("name").asText(), 1, 0, 0, 1, 1, 1, json);
        c.setBGImage(getCharacterBGImage(c));

        return c;
    }

    private JsonNode getCharacterJSON(String name) {
        var dir = new File(basePath + "data/");
        if (!dir.exists()) dir.mkdirs();

        var file = new File(basePath + "data/" + name + ".json");
        if (file.exists()) {
            try {
                var json = mapper.readTree(file);
                if (json.isEmpty()) throw new IllegalStateException("File " + file.getAbsolutePath() + " seems to be empty");
                return json;
            } catch (Exception e) {
                e.printStackTrace();
                System.err.println("Redownloading");
            }
        }
        return downloadCharacterJSON(name, file);
    }

    private JsonNode downloadCharacterJSON(String name, File file) {
        var requestCharacter = new Request.Builder().get().url(apiURL + "/characters?query=" + name).build();
        var requestTalents = new Request.Builder().get().url(apiURL + "/talents?query=" + name).build();
        try (var responseCharacter = client.newCall(requestCharacter).execute(); var responseTalents = client.newCall(requestTalents).execute()) {
            if (!responseCharacter.isSuccessful()) {
                System.err.println("Error when getting char " + name + ": " + responseCharacter.code() + " " + responseCharacter.message());
            }
            if (!responseTalents.isSuccessful()) {
                System.err.println("Error when getting talents for " + name + ": " + responseTalents.code() + " " + responseTalents.message());
            }

            var jsonCharacter = mapper.readTree(responseCharacter.body().bytes());
            var jsonTalents = mapper.readTree(responseTalents.body().bytes());
            ((ObjectNode) jsonCharacter).set("talents", jsonTalents);
            file.createNewFile();
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, jsonCharacter);

            return jsonCharacter;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    private BufferedImage getCharacterBGImage(Character character) {
        var dir = new File(basePath + "background/");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        var file = new File(basePath + "background/" + character.name() + ".png");
        if (file.exists()) {
            try {
                var image = ImageIO.read(file);
                if (image != null) return image;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        downloadCharacterBGImage(character, file);

        try {
            if (!file.exists()) throw new IllegalStateException("Character image not found!");
            return ImageIO.read(file);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    private void downloadCharacterBGImage(Character character, File file) {
        var json = character.getJson();
        String imageURL = null;
        if (json.has("images") && json.get("images").has("cover2")) imageURL = json.get("images").get("cover2").asText();
        else {
            System.err.println("No image link in db found for " + character.name() + "\nTrying from custom links");
            if (backgrounds != null) imageURL = backgrounds.get(character.name()).asText();
        }
        if (imageURL == null) return;

        var imageRequest = new Request.Builder().get().url(imageURL).build();
        try (var imageResponse = client.newCall(imageRequest).execute()) {
            var bytes = imageResponse.body().bytes();
            file.createNewFile();
            var stream = new FileOutputStream(file);
            stream.write(bytes);
            stream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
