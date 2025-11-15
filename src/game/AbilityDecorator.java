package game;

public class AbilityDecorator {
    private final String name;

    public AbilityDecorator(String name) {
        this.name = name;
    }

    public String description() {
        return name;
    }
}
