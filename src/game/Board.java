package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Board {
    private static Board instance;

    private final int width;
    private final int height;

    private final List<House> houses = new ArrayList<>();
    private final List<Entity> entities = new ArrayList<>();

    private Board(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public static synchronized Board getInstance(int width, int height) {
        if (instance == null) {
            instance = new Board(width, height);
        }
        return instance;
    }

    public static synchronized void reset() {
        instance = null;
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public void addHouse(House h) { houses.add(h); }
    public void addEntity(Entity e) { entities.add(e); }

    public List<House> getHouses() { return Collections.unmodifiableList(houses); }
    public List<Entity> getEntities() { return Collections.unmodifiableList(entities); }

    public String render() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Board: %dx%d\n\n", width, height));
        sb.append("HOUSES:\n");
        for (House h : houses) {
            sb.append(h.render()).append("\n");
        }
        sb.append("\nENTITIES:\n");
        for (Entity e : entities) {
            sb.append(e.render()).append("\n");
        }
        return sb.toString();
    }
}
