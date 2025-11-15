package game;

import java.util.ArrayList;
import java.util.List;


public class Group implements Entity {
    private final String name;
    private final List<Character> members = new ArrayList<>();
    private int x;
    private int y;

    public Group(String name) {
        this.name = name;
        this.x = 0; this.y = 0;
    }

    public void add(Character c) {
        members.add(c);
    }

    @Override public int getX() { return x; }
    @Override public int getY() { return y; }

    @Override
    public int getWidth() {
        int total = 0;
        for (Character c : members) total += c.getWidth();
        return total;
    }

    @Override
    public int getHeight() {
        int max = 0;
        for (Character c : members) if (c.getHeight() > max) max = c.getHeight();
        return max;
    }

    @Override
    public String id() { return "Group:" + name; }

    @Override
    public boolean moveTo(int nx, int ny) {
        Board board = Board.getInstance(0,0);
        int w = getWidth();
        int h = getHeight();
        if (nx < 0 || ny < 0 || nx + w > board.getWidth() || ny + h > board.getHeight()) return false;

        for (House house : board.getHouses()) {
            if (!(nx + w <= house.getX() || house.getX() + house.getWidth() <= nx
                    || ny + h <= house.getY() || house.getY() + house.getHeight() <= ny)) {
                return false;
            }
        }

        for (Entity e : board.getEntities()) {
            if (e == this) continue;
            if (e instanceof Character) {
                Character ch = (Character) e;
                if (members.contains(ch)) continue;
            }
            if (!(nx + w <= e.getX() || e.getX() + e.getWidth() <= nx
                    || ny + h <= e.getY() || e.getY() + e.getHeight() <= ny)) {
                return false;
            }
        }

        this.x = nx; this.y = ny;
        int cx = nx;
        for (Character c : members) {
            c.moveTo(cx, ny);
            cx += c.getWidth();
        }
        return true;
    }

    @Override
    public String render() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s: pos=(%d,%d) size=(%dx%d) members:\n", name, x, y, getWidth(), getHeight()));
        for (Character c : members) {
            sb.append("  - ").append(c.render()).append("\n");
        }
        return sb.toString().trim();
    }
}
