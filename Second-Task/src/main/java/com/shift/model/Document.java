package com.shift.model;



public class Document {
    private long fileSize;
    private int wordCount;
    private int charCount;
    private String longestWord;
    private double avgWordLength;
     
    
    public Document() {};
    
    
    
    public Document(long fileSize, int wordCount, int charCount, String longestWord, double avgWordLength) {
		
		this.fileSize = fileSize;
		this.wordCount = wordCount;
		this.charCount = charCount;
		this.longestWord = longestWord;
		this.avgWordLength = avgWordLength;
	}



	// Getters and Setters
    public long getFileSize() {
        return fileSize;
    }
    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }
    public int getWordCount() {
        return wordCount;
    }
    public void setWordCount(int wordCount) {
        this.wordCount = wordCount;
    }
    public int getCharCount() {
        return charCount;
    }
    public void setCharCount(int charCount) {
        this.charCount = charCount;
    }
    public String getLongestWord() {
        return longestWord;
    }
    public void setLongestWord(String longestWord) {
        this.longestWord = longestWord;
    }
    public double getAvgWordLength() {
        return avgWordLength;
    }
    public void setAvgWordLength(double avgWordLength) {
        this.avgWordLength = avgWordLength;
    }
    
    
}
