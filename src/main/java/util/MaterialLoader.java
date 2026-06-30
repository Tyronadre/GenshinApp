package util;

import okhttp3.OkHttpClient;
import okhttp3.Request;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class MaterialLoader {
    private static final String api = "https://wiki.hoyolab.com/_ipx/f_webp/https://bbs.hoyolab.com/hoyowiki/picture/object/";
    static String basePath = "GenshinApp/src/main/resources/data/materials/";

    static OkHttpClient client = new OkHttpClient();

    public static BufferedImage getMaterialImage(String name) {
        var dir = new File(basePath);
        if (!dir.exists()) dir.mkdir();

        var file = new File(basePath + name.replace(" ", "_") + ".png");
        if (file.exists()) {
            try {
                var image = ImageIO.read(file);
                if (image != null) return image;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

//        downloadMaterialImage(name, file);
//
//        try {
//            if (!file.exists()) throw new IllegalStateException("Material image " + name + " not found!");
//            return ImageIO.read(file);
//        } catch (Exception e) {
//            System.err.println(e.getMessage());
//        }
        return null;
    }



    private static void downloadMaterialImage(String name, File file) {
        var url = api + name.replace(" ", "%2520") + "_icon.png";
        var imageRequest = new Request.Builder().get().url(url).build();
        try (var imageResponse = client.newCall(imageRequest).execute()) {
            if (!imageResponse.isSuccessful()) throw new IllegalStateException("Error getting material image: " + name + ". " + imageResponse.message());
            file.createNewFile();
            var stream = new FileOutputStream(file);
            stream.write(imageResponse.body().bytes());
            stream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
