package org.example.view;

import org.example.model.Room;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JToolBar;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.Observable;
import java.util.Observer;

/**
 * Вид пульта: сам пульт (JToolBar с 4 кнопками) и подпись, на какое устройство
 * он сейчас переключён. Пульт приходит снаружи — вид его только показывает.
 */
public class RemotePanel extends JPanel implements Observer {
    private static final long serialVersionUID = 1L;

    private final transient Room room;
    private final JLabel currentLabel = new JLabel();

    public RemotePanel(Room room, JToolBar remote) {
        this.room = room;

        setLayout(new BorderLayout());
        setBackground(new Color(34, 34, 40));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(170, 440));

        JLabel title = new JLabel("ПУЛЬТ");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        currentLabel.setForeground(new Color(255, 220, 120));
        currentLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        currentLabel.setHorizontalAlignment(JLabel.CENTER);
        currentLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        add(title, BorderLayout.NORTH);
        add(remote, BorderLayout.CENTER);
        add(currentLabel, BorderLayout.SOUTH);

        refresh();
    }

    @Override
    public void update(Observable o, Object arg) {
        refresh();
    }

    private void refresh() {
        if (room.getCurrent() != null) {
            currentLabel.setText("Управляет: " + room.getCurrent().getName());
        }
    }
}
