package com.e1ide.windows;

import com.e1ide.HistoryReader;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;

public class W_Search extends JFrame {
    private JPanel SearchPanel;
    private JTextField SearchField;
    private JButton up;
    private JButton down;
    private JTable table;
    private ArrayList<int[]> foundAll = new ArrayList<>();
    int currentPosition = 0;

    public W_Search(JTable table, String title) throws HeadlessException {
        super(title);
        setSize(1000, 80);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        this.table = table;
        this.table.setCellSelectionEnabled(true);
        this.table.setColumnSelectionAllowed(true);
        this.table.setRowSelectionAllowed(true);
        this.table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        SearchPanel = new JPanel();
        SearchField = new JTextField();
        SearchField.setPreferredSize(new Dimension(800, 27));
        up = new JButton("<<");
        down = new JButton(">>");
        up.setActionCommand("up");
        down.setActionCommand("down");

        SearchPanel.add(SearchField);
        SearchPanel.add(up);
        SearchPanel.add(down);

        getContentPane().add(SearchPanel);

        ActionListener buttonsListener = new ButtonsListener();
        up.addActionListener(buttonsListener);
        down.addActionListener(buttonsListener);

        SearchField.requestFocusInWindow();

        SearchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                SearchInTable();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                SearchInTable();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                SearchInTable();
            }
        });
    }

    private class ButtonsListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            int[] row;

            if (foundAll.isEmpty()) return;

            if (command.equals("down")) {
                System.out.println("DOWN");
                if (currentPosition != foundAll.size()) {
                    currentPosition++;
                    row = foundAll.get(currentPosition - 1);
                    table.changeSelection(row[0], row[1], false, false);
//                    table.clearSelection();
//                    table.addRowSelectionInterval(row[0], row[0]);
//                    table.addColumnSelectionInterval(row[1], row[1]);
//                    table.scrollRectToVisible(table.getCellRect(row[0], row[1], true));
                } else if (currentPosition == foundAll.size()) {
                    currentPosition = 1;
                    row = foundAll.get(currentPosition - 1);
                    table.changeSelection(row[0], row[1], false, false);
//                    table.clearSelection();
//                    table.addRowSelectionInterval(row[0], row[0]);
//                    table.addColumnSelectionInterval(row[1], row[1]);
//                    table.scrollRectToVisible(table.getCellRect(row[0], row[1], true));
                }
            }

            if (command.equals("up")) {
                System.out.println("UP");
                if (currentPosition <= 1) {
                    currentPosition = foundAll.size();
                    row = foundAll.get(currentPosition - 1);
                    table.changeSelection(row[0], row[1], false, false);
//                    table.clearSelection();
//                    table.addRowSelectionInterval(row[0], row[0]);
//                    table.addColumnSelectionInterval(row[1], row[1]);
//                    table.scrollRectToVisible(table.getCellRect(row[0], row[1], true));
                } else {
                    currentPosition--;
                    row = foundAll.get(currentPosition - 1);
                    table.changeSelection(row[0], row[1], false, false);
//                    table.clearSelection();
//                    table.addRowSelectionInterval(row[0], row[0]);
//                    table.addColumnSelectionInterval(row[1], row[1]);
//                    table.scrollRectToVisible(table.getCellRect(row[0], row[1], true));
                }

            }
        }
    }

    private void SearchInTable() {
        TableModel dtm = table.getModel(); // search here
        int columnCount = dtm.getColumnCount();
        int rowsCount = dtm.getRowCount();
        String str;
        String search = SearchField.getText();
        foundAll.clear();
        currentPosition = 0;

        if (columnCount == 2) {
            for (int i = 0; i < rowsCount; i++) {
                str = (String) dtm.getValueAt(i, 0);
                if (str.toLowerCase().contains(search.toLowerCase())) {
                    int[] pos = new int[2];
                    pos[0] = i;
                    pos[1] = 0;
                    foundAll.add(pos);
                }
            }
        }

        if (columnCount > 2) {
            for (int i = 0; i < rowsCount; i++) {
                for (int j = 1; j < columnCount - 2; j++) {
                    str = (String) dtm.getValueAt(i, j);
                    if (str.toLowerCase().contains(search.toLowerCase())) {
                        int[] pos = new int[2];
                        pos[0] = i;
                        pos[1] = j;
                        foundAll.add(pos);
                    }
                }
            }
        }
    }

    public void RefreshSearch() {
        SearchInTable();
    }

}
