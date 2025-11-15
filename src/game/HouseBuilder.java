package game;

public class HouseBuilder {
    private String name = "House";
    private int x = 0;
    private int y = 0;
    private int width = 5;
    private int height = 5;
    private String material = "concrete";
    private String style = "standard";

    public HouseBuilder setName(String name) { this.name = name; return this; }
    public HouseBuilder setPosition(int x, int y) { this.x = x; this.y = y; return this; }
    public HouseBuilder setSize(int width, int height) { this.width = width; this.height = height; return this; }
    public HouseBuilder setMaterial(String material) { this.material = material; return this; }
    public HouseBuilder setStyle(String style) { this.style = style; return this; }

    public House build() {
        return new House(name, x, y, width, height, material, style);
    }
}
