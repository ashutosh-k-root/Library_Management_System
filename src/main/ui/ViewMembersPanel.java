package main.ui;

import main.utils.FileHandler;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewMembersPanel extends JPanel {
    private static final String MEMBERS_FILE = "resources/members_data.txt";

    public ViewMembersPanel() {
        setLayout(new BorderLayout());

        // Text area to display members
        JTextArea membersArea = new JTextArea();
        membersArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(membersArea);

        // Refresh button
        JButton refreshButton = new JButton("Refresh");

        // Adding components to the panel
        add(new JLabel("Registered Members:"), BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(refreshButton, BorderLayout.SOUTH);

        // Load members initially
        loadMembers(membersArea);

        // Refresh button action
        refreshButton.addActionListener(e -> loadMembers(membersArea));
    }

    private void loadMembers(JTextArea membersArea) {
        // Read members from the file
        ArrayList<String> members = FileHandler.readFile(MEMBERS_FILE);

        if (members.isEmpty()) {
            membersArea.setText("No members registered.");
        } else {
            StringBuilder displayText = new StringBuilder("Member List:\n\n");
            for (String member : members) {
                displayText.append(member).append("\n");
            }
            membersArea.setText(displayText.toString());
        }
    }
}
