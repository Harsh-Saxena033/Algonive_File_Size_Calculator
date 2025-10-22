package com.shift.repo;

import java.io.File;
import java.nio.file.Files;

public class FileRepository {

    public String readFile(File file) throws Exception {
        return new String(Files.readAllBytes(file.toPath()));
    }
}
