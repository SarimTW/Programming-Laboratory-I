package workshopregistrationform;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class WorkshopRegistrationForm {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Workshop Registration");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JTextField nameField = new JTextField(12);
        JComboBox<String> workshopBox = new JComboBox<>(new String[]{"Robotics", "Design", "Coding"});
        workshopBox.setSelectedIndex(-1);

        JRadioButton morningBtn = new JRadioButton("Morning");
        JRadioButton afternoonBtn = new JRadioButton("Afternoon");
        ButtonGroup sessionGroup = new ButtonGroup();
        sessionGroup.add(morningBtn);
        sessionGroup.add(afternoonBtn);

        JCheckBox kitBox = new JCheckBox("Materials kit (+30 TL)");
        JLabel feeLabel = new JLabel("0 TL");
        JLabel warningLabel = new JLabel(" ");
        warningLabel.setForeground(Color.RED);

        JTextArea summaryArea = new JTextArea(6, 18);
        summaryArea.setEditable(false);

        JButton confirmBtn = new JButton("Confirm");
        JButton clearBtn = new JButton("Clear");

        JPanel left = new JPanel(new GridLayout(4, 1, 5, 5));
        left.add(new JLabel("Participant name:"));
        left.add(nameField);
        left.add(new JLabel("Workshop:"));
        left.add(workshopBox);

        JPanel center = new JPanel(new GridLayout(5, 1, 5, 5));
        center.add(new JLabel("Session:"));
        JPanel radios = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        radios.add(morningBtn);
        radios.add(afternoonBtn);
        center.add(radios);
        center.add(kitBox);

        JPanel feePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        feePanel.add(new JLabel("Total fee:"));
        feePanel.add(feeLabel);
        center.add(feePanel);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        buttons.add(confirmBtn);
        buttons.add(clearBtn);
        center.add(buttons);

        JPanel right = new JPanel(new BorderLayout(5, 5));
        right.add(new JLabel("Registration summary:"), BorderLayout.NORTH);
        right.add(new JScrollPane(summaryArea), BorderLayout.CENTER);

        JPanel main = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        main.add(left);
        main.add(center);
        main.add(right);

        frame.add(main, BorderLayout.CENTER);
        frame.add(warningLabel, BorderLayout.SOUTH);

        ActionListener updateFee = e -> {
            int index = workshopBox.getSelectedIndex();
            if (index == -1) {
                feeLabel.setText("0 TL");
                return;
            }
            int fee = (index == 0) ? 150 : (index == 1) ? 100 : 120;
            if (kitBox.isSelected()) {
                fee += 30;
            }
            feeLabel.setText(fee + " TL");
        };

        workshopBox.addActionListener(updateFee);
        kitBox.addActionListener(updateFee);

        confirmBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                warningLabel.setText("Enter participant name.");
                return;
            }
            if (workshopBox.getSelectedIndex() == -1) {
                warningLabel.setText("Select a workshop.");
                return;
            }
            if (!morningBtn.isSelected() && !afternoonBtn.isSelected()) {
                warningLabel.setText("Select a session.");
                return;
            }

            warningLabel.setText(" ");
            int index = workshopBox.getSelectedIndex();
            int fee = (index == 0) ? 150 : (index == 1) ? 100 : 120;
            if (kitBox.isSelected()) {
                fee += 30;
            }

            summaryArea.setText(
                "Name: " + name + "\n" +
                "Workshop: " + workshopBox.getSelectedItem() + "\n" +
                "Session: " + (morningBtn.isSelected() ? "Morning" : "Afternoon") + "\n" +
                "Materials kit: " + (kitBox.isSelected() ? "Yes" : "No") + "\n" +
                "Total fee: " + fee + " TL"
            );
        });

        clearBtn.addActionListener(e -> {
            nameField.setText("");
            workshopBox.setSelectedIndex(-1);
            sessionGroup.clearSelection();
            kitBox.setSelected(false);
            warningLabel.setText(" ");
            summaryArea.setText("");
            feeLabel.setText("0 TL");
        });

        frame.setSize(700,300);
        frame.setVisible(true);
    }
}