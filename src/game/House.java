package game;

public class House {
    private final String name;
    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final String material;
    private final String style;

    House(String name, int x, int y, int width, int height, String material, String style) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.material = material;
        this.style = style;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public boolean intersects(int px, int py, int w, int h) {
        return !(px + w <= x || x + width <= px || py + h <= y || y + height <= py);
    }

    public String render() {
        return String.format("%s: pos=(%d,%d) size=(%dx%d) material=%s style=%s",
                name, x, y, width, height, material, style);
    }
}
