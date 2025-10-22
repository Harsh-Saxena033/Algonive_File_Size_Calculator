package com.shift.service;

import java.io.File;

import com.shift.model.Document;



public interface FileService {
    Document calculateStats(File file) throws Exception;
}
