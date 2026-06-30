package gui;

import data.DataManager;
import util.FileLoader;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class WelcomePage extends JPanel {
    JScrollPane characters;
    JButton loadDataButton = new JButton("LOAD DATA");
    JButton okButton = new JButton("CLOSE");
    JPanel buttonPanel = new JPanel();

    WelcomePage() {
        loadCharacters();
        loadButtons();
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        var innerPanel = new JPanel();
        innerPanel.setLayout(new BorderLayout());

        innerPanel.setBorder(BorderFactory.createEtchedBorder());
        innerPanel.add(characters, BorderLayout.CENTER);
        innerPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(innerPanel, BorderLayout.CENTER);
    }

    private void loadButtons() {
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(loadDataButton);
        buttonPanel.add(okButton);
        buttonPanel.setBorder(BorderFactory.createEtchedBorder());
    }

    private void loadCharacters() {
        var dataManager = DataManager.INSTANCE;
        var panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        for (var character : dataManager.getCharacterList()) {
            var button = new JButton();
            button.setText(character.name());
            panel.add(button);

            button.addActionListener(e -> Gui.INSTANCE.showCharacter(character));
        }
        characters = new JScrollPane(panel);
        characters.getVerticalScrollBar().setUnitIncrement(16);
        characters.setBackground(Color.WHITE);

    }


}
