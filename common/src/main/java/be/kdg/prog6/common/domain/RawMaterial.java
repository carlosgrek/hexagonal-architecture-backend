package be.kdg.prog6.common.domain;

public class RawMaterial {
    private String name;

    public RawMaterial(String name) {
        this.name = name;
    }

    public RawMaterial() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {this.name = name;}
}
