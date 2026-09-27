package gui;

import domain.EShop;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FileMenue extends JMenu implements ActionListener {
    private EShop eshop = null;

    public FileMenue(){
        super("Datei");
        this.eshop = eshop;
        JMenuItem item = new JMenuItem("Speichern");
        item.setAccelerator(KeyStroke.getKeyStroke('S', Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx()));
        item.addActionListener(this);
        add(item);

        item = new JCheckBoxMenuItem("Checkbox-Beispiel");
        item.addActionListener(this);
        add(item);

        addSeparator();

        item = new JMenuItem("Beenden");
        item.addActionListener(this);
        add(item);
    }


    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
