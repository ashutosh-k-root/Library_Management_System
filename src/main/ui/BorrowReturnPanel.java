package main.ui;

import main.models.BorrowRecord;
import main.utils.DateUtils;
import main.utils.FileHandler;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Date;

public class BorrowReturnPanel extends JPanel {
    private static final String BORROW_RECORDS_FILE = "resources/borrow_records.txt";

    public BorrowReturnPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JTextField bookIdField = new JTextField(20);
        JTextField memberIdField = new JTextField(20);
        JButton borrowButton = new JButton("Borrow Book");
        JButton returnButton = new JButton("Return Book");

        add(new JLabel("Book ID:"));
        add(bookIdField);
        add(new JLabel("Member ID:"));
        add(memberIdField);
        add(borrowButton);
        add(returnButton);

        borrowButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String bookId = bookIdField.getText().trim();
                String memberId = memberIdField.getText().trim();

                if (bookId.isEmpty() || memberId.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Both fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Date issueDate = new Date();
                Date dueDate = DateUtils.addDays(issueDate, 7); // 1-week borrowing period
                BorrowRecord record = new BorrowRecord(bookId, memberId, issueDate, dueDate);

                ArrayList<String> borrowRecords = FileHandler.readFile(BORROW_RECORDS_FILE);
                borrowRecords.add(record.toString());
                FileHandler.writeFile(BORROW_RECORDS_FILE, borrowRecords);

                JOptionPane.showMessageDialog(null, "Book borrowed successfully! Due Date: " + DateUtils.formatDate(dueDate));
                bookIdField.setText("");
                memberIdField.setText("");
            }
        });

        returnButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String bookId = bookIdField.getText().trim();
                if (bookId.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Book ID is required!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                ArrayList<String> borrowRecords = FileHandler.readFile(BORROW_RECORDS_FILE);
                boolean found = false;

                for (int i = 0; i < borrowRecords.size(); i++) {
                    if (borrowRecords.get(i).contains("bookId='" + bookId + "'")) {
                        borrowRecords.remove(i);
                        found = true;
                        break;
                    }
                }

                if (found) {
                    FileHandler.writeFile(BORROW_RECORDS_FILE, borrowRecords);
                    JOptionPane.showMessageDialog(null, "Book returned successfully!");
                } else {
                    JOptionPane.showMessageDialog(null, "Book ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                }

                bookIdField.setText("");
            }
        });
    }
}
