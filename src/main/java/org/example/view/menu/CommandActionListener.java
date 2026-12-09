package org.example.view.menu;

import javax.swing.AbstractAction;
import javax.swing.Icon;
import java.awt.event.ActionEvent;

/** Связывает кнопку Swing с командой; сама ничего не рисует. */
public class CommandActionListener extends AbstractAction {
    private static final long serialVersionUID = 1L;

    private final transient AppCommand command;

    public CommandActionListener(String name, Icon icon, AppCommand command) {
        super(name, icon);
        this.command = command;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        command.execute();
    }
}
