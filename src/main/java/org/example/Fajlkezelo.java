package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Fajlkezelo {
    public static String nevBeolvasas(String eleresiUt) throws IOException {

        return Files.readString(Path.of(eleresiUt)).trim();
    }
}
