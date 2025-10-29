package main.ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Library Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.add("Add Book", new AddBookPanel());
        tabbedPane.addTab("View Books", new ViewBooksPanel());

        tabbedPane.add("Add Member", new AddMemberPanel());
        tabbedPane.addTab("View Members", new ViewMembersPanel());

        tabbedPane.add("Borrow/Return", new BorrowReturnPanel());
        tabbedPane.add("View Borrowed Books", new ViewBorrowedPanel());


        add(tabbedPane, BorderLayout.CENTER);
    }
}
