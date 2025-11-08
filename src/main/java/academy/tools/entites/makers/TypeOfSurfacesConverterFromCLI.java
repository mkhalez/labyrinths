package academy.tools.entites.makers;

import academy.tools.entites.dto.TypeOfSurfaces;
import picocli.CommandLine;

/**
 * Конвертация строки в сущность, содержащую графические элементы
 */
public class TypeOfSurfacesConverterFromCLI implements CommandLine.ITypeConverter<TypeOfSurfaces> {
    @Override
    public TypeOfSurfaces convert(String value) {
        return TypeOfSurfaces.fromString(value);
    }
}
