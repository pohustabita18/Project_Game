package game;

import java.util.ArrayList;
import java.util.List;

public class GameFacade {
    private final Board board;
    private final CommandManager cmdManager = new CommandManager();
    private final String sceneType;

    public GameFacade(int width, int height, String sceneType) {
        Board.reset();
        this.board = Board.getInstance(width, height);
        this.sceneType = sceneType;
    }

    public void createScene(int numberOfHouses) {
        int cols = (int) Math.ceil(Math.sqrt(numberOfHouses));
        int spacing = 8;
        int w = 5, h = 5;
        int count = 0;
        for (int r = 0; r < cols && count < numberOfHouses; r++) {
            for (int c = 0; c < cols && count < numberOfHouses; c++) {
                int x = 2 + c * (w + spacing);
                int y = 2 + r * (h + spacing);
                House house = SceneFactory.createHouse(sceneType, "House" + (count + 1), x, y, w, h);
                board.addHouse(house);
                count++;
            }
        }
    }

    public Character createCharacter(String name, int x, int y) {
        Character ch = new Character(name, x, y);
        board.addEntity(ch);
        return ch;
    }

    public Group createGroup(String name, List<Character> members) {
        Group g = new Group(name);
        for (Character c : members) {
            g.add(c);
            if (!board.getEntities().contains(c)) board.addEntity(c);
        }
        board.addEntity(g);
        return g;
    }

    public void addHouse(House house) {
        board.addHouse(house);
    }

    public boolean move(Entity e, int x, int y) {
        MoveCommand mc = new MoveCommand(e, x, y);
        boolean ok = mc.execute();
        if (ok) cmdManager.execute(mc);
        return ok;
    }

    public void undoLast() {
        cmdManager.undoLast();
    }

    public String render() {
        return board.render();
    }

    public Board getBoard() { return board; }
}
