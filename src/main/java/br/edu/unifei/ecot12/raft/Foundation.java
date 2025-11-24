package br.edu.unifei.ecot12.raft;

public class Foundation {
    private String format;
    private String material;
    private int resistance;

    // Constructor
    public Foundation(String format, String material, int resistance) {
        this.format = format;
        this.material = material;
        this.resistance = resistance;
        System.out.println("+ System: Foundation created with format " + format + " and material " + material + ".");
    }

    // Getters and Setters
    public String getFormat() {
        return format;
    }
    public void setFormat(String format) {
        this.format = format;
    }
    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        this.material = material;
    }
    public int getResistance() {
        return resistance;
    }
    public void setResistance(int resistance) {
        this.resistance = resistance;
    }
}