package academy.tools.entites;

import academy.maze.dto.TypeOfSurfaces;
import picocli.CommandLine;

public class TypeOfSurfacesConverterFromCLI implements CommandLine.ITypeConverter<TypeOfSurfaces> {
    @Override
    public TypeOfSurfaces convert(String value) {
        return TypeOfSurfaces.fromString(value);
    }
}
