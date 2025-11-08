package academy.tools.entites.makers;

import academy.tools.entites.dto.Point;
import picocli.CommandLine;

public class PointConverterFromCLI implements CommandLine.ITypeConverter<Point> {
    @Override
    public Point convert(String value) throws TypeNotPresentException {
        try {
            String[] parts = value.split(",");
            if(parts.length != 2) {
                throw new CommandLine.TypeConversionException("точка должна быть формата x,y");
            }

            int x = Integer.parseInt(parts[0].trim());
            int y = Integer.parseInt(parts[1].trim());
            return new Point(x, y);
        } catch (NumberFormatException e) {
            throw new CommandLine.TypeConversionException("не корректный формат точки: " + value);
        }
    }
}
