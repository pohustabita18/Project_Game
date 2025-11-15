package game;

public class MoveCommand implements ICommand {
    private final Entity entity;
    private final int toX;
    private final int toY;
    private final int prevX;
    private final int prevY;
    private boolean executed = false;

    public MoveCommand(Entity entity, int toX, int toY) {
        this.entity = entity;
        this.toX = toX;
        this.toY = toY;
        this.prevX = entity.getX();
        this.prevY = entity.getY();
    }

    @Override
    public boolean execute() {
        executed = entity.moveTo(toX, toY);
        return executed;
    }

    @Override
    public void undo() {
        if (executed) {
            entity.moveTo(prevX, prevY);
        }
    }
}
