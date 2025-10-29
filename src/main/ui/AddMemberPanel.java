package main.ui;

import main.models.Member;
import main.utils.FileHandler;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class AddMemberPanel extends JPanel {
    private static final String MEMBERS_FILE = "resources/members_data.txt";

    public AddMemberPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JTextField memberIdField = new JTextField(20);
        JTextField memberNameField = new JTextField(20);
        JButton addButton = new JButton("Add Member");

        add(new JLabel("Member ID:"));
        add(memberIdField);
        add(new JLabel("Name:"));
        add(memberNameField);
        add(addButton);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String memberId = memberIdField.getText().trim();
                String memberName = memberNameField.getText().trim();

                if (memberId.isEmpty() || memberName.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Both fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Member newMember = new Member(memberId, memberName);
                ArrayList<String> members = FileHandler.readFile(MEMBERS_FILE);
                members.add(newMember.toString());
                FileHandler.writeFile(MEMBERS_FILE, members);

                JOptionPane.showMessageDialog(null, "Member added successfully!");
                memberIdField.setText("");
                memberNameField.setText("");
            }
        });
    }
}
