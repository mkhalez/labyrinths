package academy.tools.entites.dto;

/**
 * Сущность содержащая графические элементы лабиринта такие как свободное пространство, стена, преграда, бустер, символ
 * пути, символ начла пути, символ конца пути
 */
public enum TypeOfSurfaces {
    ASCII("#", " ", "O", "X", ".", "*", "%"),

    GRAY_WALL("\uD83C\uDF33", "\u3000", "\uD83E\uDDCD", "❌", "\uD83D\uDFE4", "\uD83E\uDE99", "\uD83D\uDEA7");

    private final String surface;
    private final String space;
    private final String startPoint;
    private final String endPoint;
    private final String symbolOfPath;

    private final String barrier;
    private final String booster;

    TypeOfSurfaces(
            String surface,
            String space,
            String startPoint,
            String endPoint,
            String symbolOfPath,
            String booster,
            String barrier) {
        this.surface = surface;
        this.space = space;
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.symbolOfPath = symbolOfPath;
        this.booster = booster;
        this.barrier = barrier;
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

    public String getBarrier() {
        return barrier;
    }

    public String getBooster() {
        return booster;
    }

    public static TypeOfSurfaces fromString(String name) {
        return switch (name) {
            case "ASCII" -> ASCII;
            case "GRAY_WALL" -> GRAY_WALL;
            default -> throw new IllegalArgumentException("Unknown surface: " + name);
        };
    }
}
