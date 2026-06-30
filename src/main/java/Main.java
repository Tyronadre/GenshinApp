import com.formdev.flatlaf.FlatDarculaLaf;
import data.DataManager;
import gui.Gui;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import util.GoodFileReader;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        var init = DataManager.INSTANCE;

        FlatDarculaLaf.setup();
        Gui.INSTANCE.setVisible(true);
    }
}
