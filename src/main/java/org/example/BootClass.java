package org.example;

import org.example.controller.Controller;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class BootClass {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // остаётся стандартная тема
        }
        SwingUtilities.invokeLater(Controller::getInstance);
    }
}
