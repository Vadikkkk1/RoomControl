package org.example.view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class MyFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    public MyFrame() {
        super("Комната: свет и жалюзи");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void setPanels(JPanel roomPanel, JPanel remotePanel) {
        add(roomPanel, BorderLayout.CENTER);
        add(remotePanel, BorderLayout.EAST);
    }
}
