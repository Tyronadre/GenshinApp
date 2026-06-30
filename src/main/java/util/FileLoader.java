package util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Objects;

public class FileLoader {

    public static String loadFileAsString(String path) {
        StringBuilder builder = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(new File(Objects.requireNonNull(FileLoader.class.getClassLoader().getResource(path)).toURI())))) {
            String line;
            while ((line = br.readLine()) != null) {
                builder.append(line).append("\n");
            }
        } catch (NullPointerException | IOException | URISyntaxException e) {
            e.printStackTrace();
        }
        return builder.toString();
    }


}
