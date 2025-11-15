package game;

public class SceneFactory {

    public static House createHouse(String sceneType, String name, int x, int y, int w, int h) {
        HouseBuilder builder = new HouseBuilder()
                .setName(name)
                .setPosition(x, y)
                .setSize(w, h);

        switch (sceneType.toLowerCase()) {
            case "european":
                builder.setMaterial("concrete").setStyle("flat_roof");
                break;
            case "asian":
                builder.setMaterial("bamboo/wood").setStyle("curved_roof");
                break;
            case "african":
                builder.setMaterial("wattle_and_daub").setStyle("thatched");
                break;
            default:
                builder.setMaterial("unknown").setStyle("unknown");
        }
        return builder.build();
    }
}
