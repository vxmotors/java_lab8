package controller;

import model.CharacterManager;
import model.JSONExporter;
import view.CharacterView;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CharacterController {
    private CharacterManager model;
    private CharacterView view;

    public CharacterController(CharacterManager model, CharacterView view) {
        this.model = model;
        this.view = view;

        attachListeners();
    }

    private void attachListeners() {
        view.getGenerateButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateCharacter();
            }
        });

        view.getSaveStateButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveState();
            }
        });

        view.getRestoreStateButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                restoreState();
            }
        });

        view.getAddToListButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addToList();
            }
        });

        view.getExportButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                exportToJSON();
            }
        });
    }

    private void generateCharacter() {
        String name = view.getCharacterName();
        if (name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Please enter character name",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String race = view.getSelectedRace();
        String charClass = view.getSelectedClass();

        model.createCharacter(name, race, charClass);

        model.Character current = model.getCurrentCharacter();
        if (current != null) {
            view.setOutput(current.talk());
        }
    }

    private void saveState() {
        if (model.getCurrentCharacter() != null) {
            model.saveCurrentState();
            view.appendOutput("\nState saved successfully!\n");
        } else {
            JOptionPane.showMessageDialog(view, "No character to save",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void restoreState() {
        model.restoreState();
        model.Character current = model.getCurrentCharacter();
        if (current != null) {
            view.setOutput("Restored Character:\n" + current.talk());
        } else {
            view.appendOutput("\nNo saved state to restore\n");
        }
    }

    private void addToList() {
        if (model.getCurrentCharacter() != null) {
            model.addCurrentToCharacters();
            view.appendOutput("\nCharacter added to list!\n");
            view.appendOutput("Total characters: " + model.getCharacters().size() + "\n");
        } else {
            JOptionPane.showMessageDialog(view, "No character to add",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void exportToJSON() {
        if (model.getCharacters().isEmpty()) {
            JOptionPane.showMessageDialog(view, "No characters to export",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setSelectedFile(new java.io.File("characters.json"));

        if (fileChooser.showSaveDialog(view) == JFileChooser.APPROVE_OPTION) {
            JSONExporter.exportToJson(model.getCharacters(),
                    fileChooser.getSelectedFile().getPath());
            view.appendOutput("\nCharacters exported to JSON file!\n");
        }
    }
}