package academy.generators.appconfig;

import academy.tools.entites.dto.TypeOfSurfaces;

/**
 * Конфигурационный объект для создания лабиринта
 *
 * @param algorithm название алгоритма
 * @param width ширина изначальной матрицы без коридоров и стен
 * @param height высота изначальной матрицы без коридоров и стен
 * @param output файл, куда будет записан результат(опционально)
 * @param surface типы поверхностей(ASCII, GRAY_WALL(юникод-символы))
 */
public record AppConfigForGenerate(String algorithm, int width, int height, String output, TypeOfSurfaces surface) {
    //    @Override
    //    public String toString() {
    //        return
    //            """
    //                algorithm: %s
    //                width: %d
    //                height: %d
    //                output: %s
    //                """.formatted(algorithm, width, height, output);
    //    }
}
