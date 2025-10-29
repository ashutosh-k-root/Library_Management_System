package main.ui;

import main.utils.FileHandler;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;

public class AddBookPanel extends JPanel {
    public AddBookPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JTextField titleField = new JTextField(20);
        JTextField authorField = new JTextField(20);
        JTextField genreField = new JTextField(20);
        JButton addButton = new JButton("Add Book");

        add(new JLabel("Title:"));
        add(titleField);
        add(new JLabel("Author:"));
        add(authorField);
        add(new JLabel("Genre:"));
        add(genreField);
        add(addButton);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get the values from the text fields
                String title = titleField.getText();
                String author = authorField.getText();
                String genre = genreField.getText();

                if (title.isEmpty() || author.isEmpty() || genre.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "All fields must be filled!");
                    return;
                }

                // Create the book string in the format used in the file
                String newBook = String.format("Book{id='B%d', title='%s', author='%s', genre='%s'}",
                        generateBookId(), title, author, genre);

                // Read existing books and add the new book
                ArrayList<String> books = FileHandler.readFile("resources/books_data.txt");
                books.add(newBook);  // Append the new book

                // Save the updated list back to the file
                FileHandler.writeFile("resources/books_data.txt", books);

                // Show success message
                JOptionPane.showMessageDialog(null, "Book Added Successfully!");

                // Optionally clear fields after adding
                titleField.setText("");
                authorField.setText("");
                genreField.setText("");
            }
        });
    }

    // Simple method to generate a unique book ID based on existing file data
    private int generateBookId() {
        ArrayList<String> books = FileHandler.readFile("resources/books_data.txt");
        return books.size() + 1;  // Assuming the books are numbered sequentially starting from 1
    }
}
