package academy.maze.dto;

public enum TypeOfSurfaces {
    ASCII ("#", " ", "*", "$", "."),
    GRAY_WALL ("\uD83C\uDF33", "\u3000",
        "\uD83E\uDDCD", "❌", "\uD83D\uDFE4");

    private final String surface;
    private final String space;
    private final String startPoint;
    private final String endPoint;
    private final String symbolOfPath;

    TypeOfSurfaces(String surface, String space, String startPoint,
                   String endPoint, String symbolOfPath) {
        this.surface = surface;
        this.space = space;
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.symbolOfPath = symbolOfPath;
    }

    public String getSurface() {
        return surface;
    }

    public String getSpace() {
        return space;
    }

    public String getStartPoint() {
        return startPoint;
    }

    public String getEndPoint() {
        return endPoint;
    }

    public String getSymbolOfPath() {
        return symbolOfPath;
    }

    public static TypeOfSurfaces fromString(String name) {
        return switch (name) {
            case "ASCII" -> ASCII;
            case "GRAY_WALL" -> GRAY_WALL;
            default -> throw new IllegalArgumentException("Unknown surface: " + name);
        };
    }

}
