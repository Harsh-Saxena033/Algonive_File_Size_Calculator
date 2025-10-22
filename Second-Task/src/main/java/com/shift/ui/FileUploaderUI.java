package com.shift.ui;

import javax.swing.*;

import com.shift.cpntroller.FileController;
import com.shift.model.Document;

import java.awt.*;
import java.awt.event.*;
import java.io.File;


public class FileUploaderUI extends JFrame {

    private static final long serialVersionUID = 1L;
	private JButton uploadButton;
    private JTextArea resultArea;
    private FileController controller = new FileController();

    public FileUploaderUI() {
        setTitle("File Size Calculator");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        uploadButton = new JButton("Upload File");
        resultArea = new JTextArea();
        resultArea.setEditable(false);

        add(uploadButton, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        uploadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                int option = fileChooser.showOpenDialog(FileUploaderUI.this);
                if (option == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();
                    Document stats = controller.processFile(file);
                    if (stats != null) {
                        resultArea.setText(
                            "File: " + file.getName() + "\n" +
                            "Size: " + stats.getFileSize() + " KB\n" +
                            "Characters: " + stats.getCharCount() + "\n" +
                            "Words: " + stats.getWordCount() + "\n" +
                            "Longest Word: " + stats.getLongestWord() + "\n" +
                            "Average Word Length: " + String.format("%.2f", stats.getAvgWordLength())
                        );
                    } else {
                        resultArea.setText("Failed to read the file.");
                    }
                }
            }
        });

        setVisible(true);
    }
}
