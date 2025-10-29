package main.ui;

import main.utils.DateUtils;
import main.utils.FileHandler;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;

public class ViewBorrowedPanel extends JPanel {
    private static final String BORROW_RECORDS_FILE = "resources/borrow_records.txt";

    public ViewBorrowedPanel() {
        setLayout(new BorderLayout());

        JTextArea borrowedBooksArea = new JTextArea();
        borrowedBooksArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(borrowedBooksArea);
        add(scrollPane, BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh");
        add(refreshButton, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> {
            ArrayList<String> borrowRecords = FileHandler.readFile(BORROW_RECORDS_FILE);
            StringBuilder displayText = new StringBuilder("Borrowed Books:\n\n");

            for (String record : borrowRecords) {
                displayText.append(record);

                try {
                    String dueDateStr = record.split("dueDate=")[1].split("}")[0];
                    Date dueDate = DateUtils.parseDate(dueDateStr);

                    if (new Date().after(dueDate)) {
                        displayText.append(" - OVERDUE!");
                    }
                } catch (ParseException | ArrayIndexOutOfBoundsException ex) {
                    // Handle parsing issues
                }

                displayText.append("\n");
            }

            borrowedBooksArea.setText(displayText.toString());
        });
    }
}

