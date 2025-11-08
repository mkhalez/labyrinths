package academy.solvers.appconfig;

import academy.tools.entites.dto.Point;
import academy.tools.entites.dto.TypeOfSurfaces;

/**
 * Конфигурационный объект для решения лабиринтов
 * @param algorithm алгоритм решения
 * @param fileWithMaze файл с лабиринтом
 * @param start изначальная точка в матрице без коридоров и стен, причем надо указать строку и столбец,
 *              в котором находится стартовый элемент, считай с 0
 * @param end конечная точка в матрице без коридоров и стен, причем надо указать строку и столбец,
 *              в котором находится конечный элемент, считай с 0
 * @param output файл куда можно записать результат(опционально)
 * @param surface типы поверхностей(ASCII, GRAY_WALL(юникод-символы))
 */
public record AppConfigForSolve(String algorithm, String fileWithMaze, Point start, Point end, String output, TypeOfSurfaces surface) {
}

