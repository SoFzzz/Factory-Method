package com.globaldocs;

import com.globaldocs.gui.GlobalDocsGUI;

import javax.swing.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Failed to initialize standard look and feel", e);
        }

        SwingUtilities.invokeLater(() -> {
            GlobalDocsGUI gui = new GlobalDocsGUI();
            gui.setVisible(true);
        });
    }
}
