package academy.tools.entites.makers;

import academy.tools.entites.dto.Point;
import picocli.CommandLine.TypeConversionException;
import picocli.CommandLine.ITypeConverter;

/**
 * Класс помогающий сконвертировать строку в сущность точка
 */
public class PointConverterFromCLI{

    public Point convert(String value) throws Exception {
        try {
            String[] parts = value.split(",");
            if(parts.length != 2) {
                throw new TypeConversionException("Invalid point format: " + value + ", expected format: x,y");
            }

            int x = Integer.parseInt(parts[0].trim());
            int y = Integer.parseInt(parts[1].trim());
            return new Point(x, y);
        } catch (NumberFormatException e) {
            throw new TypeConversionException("Invalid point format: " + value + ", expected format: x,y");
        }
    }
}
