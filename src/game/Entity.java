package game;

public interface Entity {
    int getX();
    int getY();
    int getWidth();
    int getHeight();

    boolean moveTo(int x, int y);

    String id();

    String render();
}

