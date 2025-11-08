package academy.generators.appconfig;

import academy.tools.entites.dto.TypeOfSurfaces;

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
