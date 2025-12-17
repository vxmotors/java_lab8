package view;

import javax.swing.*;
import java.awt.*;

public class CharacterView extends JFrame {
    private JTextField nameField;
    private JComboBox<String> raceComboBox;
    private JComboBox<String> classComboBox;
    private JTextArea outputArea;
    private JButton generateButton;
    private JButton saveStateButton;
    private JButton restoreStateButton;
    private JButton addToListButton;
    private JButton exportButton;

    public CharacterView() {
        setTitle("DnD Character Generator");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Панель введення
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Character Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Race:"));
        raceComboBox = new JComboBox<>(new String[]{"Halfling", "Goblin"});
        inputPanel.add(raceComboBox);

        inputPanel.add(new JLabel("Class:"));
        classComboBox = new JComboBox<>(new String[]{"Paladin", "Rogue"});
        inputPanel.add(classComboBox);

        add(inputPanel, BorderLayout.NORTH);

        // Панель кнопок
        JPanel buttonPanel = new JPanel(new FlowLayout());

        generateButton = new JButton("Generate Character");
        saveStateButton = new JButton("Save State");
        restoreStateButton = new JButton("Restore State");
        addToListButton = new JButton("Add to List");
        exportButton = new JButton("Export to JSON");

        buttonPanel.add(generateButton);
        buttonPanel.add(saveStateButton);
        buttonPanel.add(restoreStateButton);
        buttonPanel.add(addToListButton);
        buttonPanel.add(exportButton);

        add(buttonPanel, BorderLayout.CENTER);

        // Область виводу
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Character Info"));

        add(scrollPane, BorderLayout.SOUTH);
    }

    public String getCharacterName() {
        return nameField.getText();
    }

    public String getSelectedRace() {
        return (String) raceComboBox.getSelectedItem();
    }

    public String getSelectedClass() {
        return (String) classComboBox.getSelectedItem();
    }

    public void setOutput(String text) {
        outputArea.setText(text);
    }

    public void appendOutput(String text) {
        outputArea.append(text);
    }

    public JButton getGenerateButton() {
        return generateButton;
    }

    public JButton getSaveStateButton() {
        return saveStateButton;
    }

    public JButton getRestoreStateButton() {
        return restoreStateButton;
    }

    public JButton getAddToListButton() {
        return addToListButton;
    }

    public JButton getExportButton() {
        return exportButton;
    }
}