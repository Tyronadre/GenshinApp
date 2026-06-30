package gui;

import data.Character;
import data.CharacterUtil;
import org.imgscalr.Scalr;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.image.BufferedImage;

public class CharacterUI extends JPanel {

    private Character character;
    private JPanel characterPanel;
    private JLabel nameLabel;
    private JSpinner levelField;
    private JLabel levelLabel;
    private JButton levelUpButton;
    private JButton ascensionButton;
    private JSpinner constellationField;
    private JSpinner talent1Field;
    private JLabel talent1Label;
    private JButton talent1UpButton;
    private JSpinner talent2Field;
    private JLabel talent2Label;
    private JButton talent2UpButton;
    private JSpinner talent3Field;
    private JLabel talent3Label;
    private JButton talent3UpButton;
    private JLabel wikiLink;
    private GridBagConstraints c;
    private ResourcesUI resourcesUI;
    BufferedImage image;
    BufferedImage resizedImage;

    ComponentListener resizeListener;


    public CharacterUI() {
        super();
        var welcomeButton = new JButton("Welcome");
        welcomeButton.addActionListener(e -> Gui.INSTANCE.showHome());
        this.setLayout(new BorderLayout());

        this.add(welcomeButton, BorderLayout.NORTH);

        createCharacterPanel();
        characterPanel.setBorder(BorderFactory.createTitledBorder("Character"));
        this.add(characterPanel, BorderLayout.WEST);

        this.resourcesUI = new ResourcesUI(this);
        this.add(resourcesUI, BorderLayout.SOUTH);


        this.resizeListener = new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                super.componentResized(e);
                if (e.getComponent().getHeight() == resizedImage.getHeight()) return;
                if (image != null){
                    resizedImage = Scalr.resize(image, Scalr.Method.AUTOMATIC, Scalr.Mode.FIT_TO_HEIGHT, Math.min(getWidth(), image.getWidth()), Math.min(getHeight(), image.getHeight()), Scalr.OP_ANTIALIAS);
                    System.out.println("resize");
                }
            }
        };
        this.addComponentListener(resizeListener);
    }

    private void createCharacterPanel() {
        this.characterPanel = new JPanel();
        characterPanel.setLayout(new GridBagLayout());
        characterPanel.setOpaque(false);
        this.c = new GridBagConstraints();

        Font font = UIManager.getFont("defaultFont");
        Font newFont = font.deriveFont(24f);
        UIManager.put("defaultFont", newFont);

        nameLabel = new JLabel("Kein Charakter ausgewählt");
        var verticalSpacer = Box.createVerticalStrut(10);
        newFont = font.deriveFont(16f);
        UIManager.put("defaultFont", newFont);
        var levelLabel = new JLabel("Level: ");
        var talent1Label = new JLabel("Talent 1: ");
        var talent2Label = new JLabel("Talent 2: ");
        var talent3Label = new JLabel("Talent 3: ");
        this.levelField = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        this.levelLabel = new JLabel("/?");
        this.levelUpButton = new JButton("Level Up");
        levelUpButton.addActionListener(this::levelUpButtonEvent);
        this.ascensionButton = new JButton("Ascension");
        ascensionButton.addActionListener(e -> ascend());
        var constellationLabel = new JLabel("Constellation: ");
        this.constellationField = new JSpinner(new SpinnerNumberModel(0, 0, 6, 1));
        this.talent1Field = new JSpinner(new SpinnerNumberModel(0, 0, 0, 1));
        this.talent1Label = new JLabel("/?");
        this.talent1UpButton = new JButton("Talent 1 Up");
        talent1UpButton.addActionListener(e -> setTalent1(character.talent1() + 1));
        this.talent2Field = new JSpinner(new SpinnerNumberModel(0, 0, 0, 1));
        this.talent2Label = new JLabel("/?");
        this.talent2UpButton = new JButton("Talent 2 Up");
        talent2UpButton.addActionListener(e -> setTalent2(character.talent2() + 1));
        this.talent3Field = new JSpinner(new SpinnerNumberModel(0, 0, 0, 1));
        this.talent3Label = new JLabel("/?");
        this.talent3UpButton = new JButton("Talent 3 Up");
        talent3UpButton.addActionListener(e -> setTalent3(character.talent3() + 1));
        this.wikiLink = new JLabel("Wiki Link: ?");

        c.gridx = 0;
        c.gridy = 0;
        c.insets = new Insets(5, 5, 5, 5);
        c.gridwidth = 4;
        c.fill = GridBagConstraints.HORIZONTAL;
        characterPanel.add(nameLabel, c);
        c.gridy++;
        characterPanel.add(verticalSpacer, c);
        c.gridwidth = 1;
        c.gridy++;
        characterPanel.add(levelLabel, c);
        c.gridx = 1;
        characterPanel.add(this.levelField, c);
        c.gridx = 2;
        characterPanel.add(this.levelLabel, c);
        c.gridx = 3;
        characterPanel.add(this.levelUpButton, c);
        characterPanel.add(this.ascensionButton, c);
        c.gridy++;
        c.gridx = 0;
        characterPanel.add(constellationLabel, c);
        c.gridx = 1;
        characterPanel.add(this.constellationField, c);
        c.gridy++;
        c.gridx = 0;
        characterPanel.add(talent1Label, c);
        c.gridx = 1;
        characterPanel.add(this.talent1Field, c);
        c.gridx = 2;
        characterPanel.add(this.talent1Label, c);
        c.gridx = 3;
        characterPanel.add(this.talent1UpButton, c);
        c.gridy++;
        c.gridx = 0;
        characterPanel.add(talent2Label, c);
        c.gridx = 1;
        characterPanel.add(this.talent2Field, c);
        c.gridx = 2;
        characterPanel.add(this.talent2Label, c);
        c.gridx = 3;
        characterPanel.add(this.talent2UpButton, c);
        c.gridy++;
        c.gridx = 0;
        characterPanel.add(talent3Label, c);
        c.gridx = 1;
        characterPanel.add(this.talent3Field, c);
        c.gridx = 2;
        characterPanel.add(this.talent3Label, c);
        c.gridx = 3;
        characterPanel.add(this.talent3UpButton, c);
        UIManager.put("defaultFont", font);
    }

    private void levelUpButtonEvent(ActionEvent e) {
        if ((e.getModifiers() & ActionEvent.SHIFT_MASK) != 0) setLevel(CharacterUtil.getMaxLevel(character.ascension()));
        else setLevel(character.level() + 1);
    }

    private void setTalent1(int i) {
        character.setTalent1(i);
        updateLabels();
    }

    private void setTalent2(int i) {
        character.setTalent2(i);
        updateLabels();
    }

    private void setTalent3(int i) {
        character.setTalent3(i);
        updateLabels();
    }

    private void setLevel(int i) {
        character.setLevel(i);
        updateLabels();
    }

    private void ascend() {
        character.ascend();
        updateLabels();
    }

    public void setCharacter(Character character) {
        this.character = character;
        resourcesUI.setCharacter(character);
        updateLabels();
    }

    private void updateLabels() {
        nameLabel.setText("Name: " + character.name());
        levelLabel.setText("/" + CharacterUtil.getMaxLevel(character.ascension()));
        if (CharacterUtil.isAscensionLevel(character.level()) && !character.isAscended()) {
            levelUpButton.setVisible(false);
            ascensionButton.setVisible(true);
        } else {
            if (CharacterUtil.getMaxLevel() != character.level()) levelUpButton.setVisible(true);
            ascensionButton.setVisible(false);
        }
        talent1Field.setValue(character.talent1());
        talent1Label.setText("/" + CharacterUtil.getMaxTalentLevel(character.ascension()));
        talent2Field.setValue(character.talent2());
        talent2Label.setText("/" + CharacterUtil.getMaxTalentLevel(character.ascension()));
        talent3Field.setValue(character.talent3());
        talent3Label.setText("/" + CharacterUtil.getMaxTalentLevel(character.ascension()));
        this.image = character.getBGImage();
        if (image == null) this.resizedImage = null;
        else this.resizedImage = Scalr.resize(image, Scalr.Method.AUTOMATIC, Scalr.Mode.FIT_TO_WIDTH, Math.min(getWidth(), image.getWidth()), Math.min(getHeight(), image.getHeight()), Scalr.OP_ANTIALIAS);
        ((SpinnerNumberModel) this.levelField.getModel()).setMaximum(CharacterUtil.getMaxLevel(character.ascension()));
        ((SpinnerNumberModel) this.talent1Field.getModel()).setMaximum(CharacterUtil.getMaxTalentLevel(character.ascension()));
        ((SpinnerNumberModel) this.talent2Field.getModel()).setMaximum(CharacterUtil.getMaxTalentLevel(character.ascension()));
        ((SpinnerNumberModel) this.talent3Field.getModel()).setMaximum(CharacterUtil.getMaxTalentLevel(character.ascension()));
        this.levelField.getModel().setValue(character.level());
        this.constellationField.getModel().setValue(character.constellation());
        this.talent1Field.getModel().setValue(character.talent1());
        this.talent2Field.getModel().setValue(character.talent2());
        this.talent3Field.getModel().setValue(character.talent3());

        this.resourcesUI.onUpdate();

        validate();
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (this.resizedImage != null) g.drawImage(resizedImage, Math.max(0, this.getWidth() - resizedImage.getWidth()), 0, this);
    }
}
