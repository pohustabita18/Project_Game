package game;


public interface ICommand {
    boolean execute();
    void undo();
}
