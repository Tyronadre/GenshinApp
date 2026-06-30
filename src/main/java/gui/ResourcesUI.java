package gui;

import data.Character;
import data.CharacterMaterials;

import javax.swing.*;
import java.awt.*;
import java.util.Comparator;
import java.util.List;

public class ResourcesUI extends JPanel {
    private List<MaterialIcon> materials;
    private Character character;
    private CharacterUI characterUI;
    private CharacterMaterials characterMaterials;
    private JScrollPane scrollPane;

    public ResourcesUI(CharacterUI characterUI) {
        this.characterUI = characterUI;
        setOpaque(false);
        setBorder(BorderFactory.createLineBorder(Color.black));
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));

        scrollPane = new JScrollPane();
        scrollPane.setOpaque(false);
        scrollPane.getHorizontalScrollBar().setUnitIncrement(8);
        add(scrollPane);
    }

    public void setCharacter(Character character) {
        this.character = character;

        if (character == null) return;

        characterMaterials = character.characterMaterials();

        JPanel contentPanel = new JPanel();contentPanel.setOpaque(false);
        contentPanel.setLayout(new GridBagLayout());
        var c = new GridBagConstraints();

        c.gridx = 0;
        c.gridy = 0;
        c.insets = new Insets(3, 3, 3, 3);
        c.fill = GridBagConstraints.VERTICAL;
        add(Box.createVerticalStrut(100));

        characterMaterials.requiredMaterials().entrySet().stream().sorted(Comparator.comparingInt(o -> o.getKey().id())).forEach(it -> {
            c.gridx++;
            contentPanel.add(new MaterialIcon(it.getKey(), characterMaterials), c);
        });

        scrollPane.setViewportView(contentPanel);

    }

    public void onUpdate() {

    }
}
