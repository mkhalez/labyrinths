package academy.maze.dto;

public enum TypeOfSurfaces {
    ASCII ("#", " "),
    GRAY_WALL ("\uD83D\uDFEA", "\u3000");

    private final String surface;
    private final String space;

    TypeOfSurfaces(String surface, String space) {
        this.surface = surface;
        this.space = space;
    }

    public String getSurface() {
        return surface;
    }

    public String getSpace() {
        return space;
    }

    public static TypeOfSurfaces fromString(String name) {
        return switch (name) {
            case "ASCII" -> ASCII;
            case "GRAY_WALL" -> GRAY_WALL;
            default -> throw new IllegalArgumentException("Unknown surface: " + name);
        };
    }

}
