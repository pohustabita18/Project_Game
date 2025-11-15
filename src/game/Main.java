package game;

import java.util.Arrays;


public class Main {
    public static void main(String[] args) {
        GameFacade facade = new GameFacade(80, 80, "European");
        facade.createScene(5);

        Character human1 = facade.createCharacter("Human1", 0, 0);
        Character human2 = facade.createCharacter("Human2", 0, 0);

        System.out.println("Move Human1 to (4,4): " + facade.move(human1, 4, 4));
        System.out.println("Move Human2 to (3,3) (over House1): " + facade.move(human2, 3, 3));
        System.out.println("Move Human2 to (20,20): " + facade.move(human2, 20, 20));

        Character sA = facade.createCharacter("SoldierA", 0, 0);
        Character sB = facade.createCharacter("SoldierB", 0, 0);
        Group squad = facade.createGroup("Squad1", Arrays.asList(sA, sB));

        System.out.println("Move group to (10,10): " + facade.move(squad, 10, 10));

        sA.addAbility(new AbilityDecorator("armor(leather)"));

        System.out.println("\n--- RENDER ---");
        System.out.println(facade.render());

        System.out.println("\nUndo last (group move)...");
        facade.undoLast();
        System.out.println("\n--- RENDER DUPA UNDO ---");
        System.out.println(facade.render());
    }
}
