package gui.EmployeeWindowActions;

import exceptions.ItemDoesNotExistException;
import gui.GUI;
import domain.EShop;
import valueobjects.Log;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ViewLogWindow extends JFrame implements ActionListener {


    private JPanel viewLogWindow;
    private JTextField itemIDField;
    private JTextArea logTextArea;
    private EShop eShop;
    private GUI guiReference;

    public ViewLogWindow(EShop eShop, GUI guiReference) {
        this.eShop = eShop;
        this.guiReference = guiReference;

        this.setTitle("View Logs for Item");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setSize(600, 400);

        viewLogWindow = new JPanel(new BorderLayout());

        // Textfeld für die Eingabe der Item-ID : wie bei add item bei customer
        itemIDField = new JTextField(10);
        JButton showLogsButton = new JButton("Logs anzeigen");

        // Textbereich für die Anzeige der Logs
        logTextArea = new JTextArea(20, 40);
        logTextArea.setEditable(false); // Nicht editierbar machen

        // Panel für die Eingabe und den Button
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Artikelnummer:"));
        inputPanel.add(itemIDField);
        inputPanel.add(showLogsButton);

        // Event Listener für den Button
        showLogsButton.addActionListener(this);

        // Panel für die Hauptansicht
        viewLogWindow.add(inputPanel, BorderLayout.NORTH);
        viewLogWindow.add(new JScrollPane(logTextArea), BorderLayout.CENTER);

        this.add(viewLogWindow);
        //this.setVisible(true);
    }

    public JPanel getPanel() {
        return viewLogWindow;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
            // Artikelnummer aus dem Textfeld lesen
            int itemID;
            try {
                itemID = Integer.parseInt(itemIDField.getText());

                // Logs für den Artikel laden
                List<Log> logs = eShop.getLogForItem(itemID);

                // Logs im Textbereich anzeigen
                logTextArea.setText(""); // Textbereich zurücksetzen

                if (logs.isEmpty()) {
                    logTextArea.append("Für diesen Artikel liegen keine Ein- und Auslagerungen vor.");
                } else {
                    Collections.sort(logs, Comparator.comparing(Log::getDate));

                    logTextArea.append("Ein- und Auslagerungen für Artikel " + itemID + ":\n");
                    for (Log log : logs) {
                        logTextArea.append(log.toString() + "\n");
                    }
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ungültige Eingabe für Artikelnummer.", "Fehler", JOptionPane.ERROR_MESSAGE);
            } catch (ItemDoesNotExistException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Artikel nicht gefunden", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

