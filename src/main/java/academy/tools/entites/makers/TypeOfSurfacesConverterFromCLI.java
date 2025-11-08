package academy.tools.entites.makers;

import academy.tools.entites.dto.TypeOfSurfaces;
import picocli.CommandLine;

public class TypeOfSurfacesConverterFromCLI implements CommandLine.ITypeConverter<TypeOfSurfaces> {
    @Override
    public TypeOfSurfaces convert(String value) {
        return TypeOfSurfaces.fromString(value);
    }
}
