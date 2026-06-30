package data;

import util.MaterialLoader;

import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class Material {
    private static final Map<Integer, Material> materialMap = new HashMap<>();
    private final Integer id;
    private final String name;
    private BufferedImage image;

    public Material(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public static Material get(int matId, String name) {
        if (materialMap.containsKey(matId)) return materialMap.get(matId);

        var material = new Material(matId, name);
        material.setImage(MaterialLoader.getMaterialImage(name));
        materialMap.put(matId, material);

        return material;
    }

    private void setImage(BufferedImage image) {
        this.image = image;
    }

    public BufferedImage image() {
        return image;
    }

    public Integer id() {
        return id;
    }

    public String name() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (Material) obj;
        return Objects.equals(this.id, that.id) && Objects.equals(this.name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "Material[" + "id=" + id + ", " + "name=" + name + ']';
    }
}
