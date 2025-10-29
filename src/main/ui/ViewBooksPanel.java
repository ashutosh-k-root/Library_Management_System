package main.ui;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import main.utils.FileHandler;

public class ViewBooksPanel extends JPanel {
    private static final String BOOKS_FILE = "resources/books_data.txt";

    public ViewBooksPanel() {
        setLayout(new BorderLayout());

        // Text area to display books
        JTextArea booksArea = new JTextArea();
        booksArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(booksArea);

        // Refresh button
        JButton refreshButton = new JButton("Refresh");

        // Adding components to the panel
        add(new JLabel("Books in Library:"), BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(refreshButton, BorderLayout.SOUTH);

        // Load books initially
        loadBooks(booksArea);

        // Refresh button action
        refreshButton.addActionListener(e -> loadBooks(booksArea));
    }

    private void loadBooks(JTextArea booksArea) {
        // Read books from the file
        ArrayList<String> books = FileHandler.readFile(BOOKS_FILE);

        if (books.isEmpty()) {
            booksArea.setText("No books available.");
        } else {
            StringBuilder displayText = new StringBuilder("Book List:\n\n");
            for (String book : books) {
                displayText.append(book).append("\n");
            }
            booksArea.setText(displayText.toString());
        }
    }
}
