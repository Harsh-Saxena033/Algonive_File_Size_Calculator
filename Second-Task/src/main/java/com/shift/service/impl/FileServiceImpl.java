package com.shift.service.impl;

import java.io.File;
import java.util.Arrays;

import com.shift.model.Document;
import com.shift.repo.FileRepository;
import com.shift.service.FileService;



public class FileServiceImpl implements FileService {

    private FileRepository fileRepository = new FileRepository();

    @Override
    public Document calculateStats(File file) throws Exception {
        String content = fileRepository.readFile(file);

        Document stats = new Document();

        // File size in KB
        stats.setFileSize(file.length() / 1024);

        // Character count
        stats.setCharCount(content.length());

        // Word count
        String[] words = content.split("\\s+");
        stats.setWordCount(words.length);

        // Longest word
        String longestWord = Arrays.stream(words)
                                   .max((a, b) -> a.length() - b.length())
                                   .orElse("");
        stats.setLongestWord(longestWord);

        // Average word length
        double avgLength = Arrays.stream(words)
                                 .mapToInt(String::length)
                                 .average()
                                 .orElse(0.0);
        stats.setAvgWordLength(avgLength);

        return stats;
    }
}
