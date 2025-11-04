package academy.appconfiguration;

import java.io.File;

public record AppConfigForGenerate(String algorithm, int width, int height, String output) {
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
