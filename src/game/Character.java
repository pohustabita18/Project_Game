package game;

import java.util.ArrayList;
import java.util.List;

public class Character implements Entity {
    private final String name;
    private int x;
    private int y;
    private final int width;
    private final int height;
    private final List<AbilityDecorator> abilities = new ArrayList<>();

    public Character(String name, int x, int y) {
        this(name, x, y, 1, 1);
    }

    public Character(String name, int x, int y, int width, int height) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override public int getX() { return x; }
    @Override public int getY() { return y; }
    @Override public int getWidth() { return width; }
    @Override public int getHeight() { return height; }

    @Override
    public String id() { return "Char:" + name; }

    @Override
    public boolean moveTo(int nx, int ny) {
        Board board = Board.getInstance(0,0);
        // limite
        if (nx < 0 || ny < 0 || nx + width > board.getWidth() || ny + height > board.getHeight()) {
            return false;
        }
        for (House h : board.getHouses()) {
            if (h.intersects(nx, ny, width, height)) return false;
        }
        for (Entity e : board.getEntities()) {
            if (e == this) continue;
            if (intersects(nx, ny, width, height, e)) return false;
        }
        this.x = nx; this.y = ny;
        return true;
    }

    private boolean intersects(int px, int py, int w, int h, Entity e) {
        return !(px + w <= e.getX() || e.getX() + e.getWidth() <= px
                || py + h <= e.getY() || e.getY() + e.getHeight() <= py);
    }

    public void addAbility(AbilityDecorator ability) {
        abilities.add(ability);
    }

    @Override
    public String render() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s: pos=(%d,%d) size=(%dx%d)", name, x, y, width, height));
        if (!abilities.isEmpty()) {
            sb.append(" abilities=[");
            for (int i = 0; i < abilities.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(abilities.get(i).description());
            }
            sb.append("]");
        }
        return sb.toString();
    }
}
