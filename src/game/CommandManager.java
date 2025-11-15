package game;

import java.util.ArrayList;
import java.util.List;

public class CommandManager {
    private final List<ICommand> history = new ArrayList<>();

    public void execute(ICommand cmd) {
        if (cmd.execute()) history.add(cmd);
    }

    public void undoLast() {
        if (history.isEmpty()) return;
        ICommand cmd = history.remove(history.size() - 1);
        cmd.undo();
    }
}
