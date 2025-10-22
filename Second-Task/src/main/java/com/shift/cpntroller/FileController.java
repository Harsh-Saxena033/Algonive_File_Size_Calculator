package com.shift.cpntroller;

import java.io.File;

import com.shift.model.Document;
import com.shift.service.FileService;
import com.shift.service.impl.FileServiceImpl;


public class FileController {

    private FileService fileService = new FileServiceImpl();

    public Document processFile(File file) {
        try {
            return fileService.calculateStats(file);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
