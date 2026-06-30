package gui;

import data.Character;
import data.DataManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Gui extends JFrame {
    public static final Gui INSTANCE = new Gui();

    JComponent welcomePage = new WelcomePage();
    CharacterUI characterPage = new CharacterUI();

    private boolean shift = false;
    private boolean ctrl = false;

    public Gui() {
        super("Genshin Impact Database");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000, 800);
        this.setMinimumSize(new Dimension(600, 800));

        var characterUI = new CharacterUI();
        characterUI.setCharacter(DataManager.INSTANCE.getCharacter("Furina"));

        this.add(welcomePage);

        loadDefaultKeybindings();

    }

    private void loadDefaultKeybindings() {
        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(e -> {
            boolean keyPressed = e.getID() == KeyEvent.KEY_PRESSED;
            boolean keyReleased = e.getID() == KeyEvent.KEY_RELEASED;

            if (e.getKeyCode() == KeyEvent.VK_SHIFT) {
                if (shift && keyReleased) shift = false;
                else if (!shift && keyPressed) shift = true;
            }
            else if (e.getKeyCode() == KeyEvent.VK_CONTROL) {
                if (ctrl && keyReleased) ctrl = false;
                else if (!ctrl && keyPressed) ctrl = true;
            }
            return false;
        });
    }

    public boolean isShift() {
        return shift;
    }

    public boolean isCtrl() {
        return ctrl;
    }

    void showCharacter(Character character) {
        this.remove(welcomePage);
        characterPage.setCharacter(character);
        this.add(characterPage);
        this.validate();
        this.repaint();
    }

    void showHome() {
        this.remove(characterPage);
        this.add(welcomePage);
        this.validate();
        this.repaint();
    }

}
