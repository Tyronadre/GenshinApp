package gui;

import data.CharacterMaterials;
import data.Material;
import org.imgscalr.Scalr;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class MaterialIcon extends JPanel {
    Material material;
    BufferedImage image;

    public static final int WIDTH = 64;
    public static final int HEIGHT = 64;
    private final CharacterMaterials characterMaterials;

    public MaterialIcon(Material material, CharacterMaterials characterMaterials) {
        if (material.image() != null)
            this.image = Scalr.resize(material.image(), Scalr.Method.ULTRA_QUALITY, Scalr.Mode.FIT_TO_WIDTH, WIDTH, HEIGHT, Scalr.OP_ANTIALIAS);

        this.material = material;
        this.characterMaterials = characterMaterials;
        setOpaque(false);
    }

    @Override
    public Dimension getMinimumSize() {
        return new Dimension(WIDTH, HEIGHT);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(WIDTH, HEIGHT);
    }


    @Override
    public Dimension getSize(Dimension rv) {
        rv.setSize(WIDTH, HEIGHT);
        return rv;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (this.image != null) g.drawImage(image, Math.max(0, this.getWidth() - image.getWidth()), 0, this);
        g.drawString(String.valueOf(characterMaterials.requiredMaterials(material)), 1, getHeight()-5);
    }
}
