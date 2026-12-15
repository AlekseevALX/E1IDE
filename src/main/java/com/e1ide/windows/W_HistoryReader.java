package com.e1ide.windows;

import com.e1ide.HistoryReader;

import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.File;
import java.util.Vector;

public class W_HistoryReader extends JFrame {
    private JPanel buttonsPanel;
    private JPanel propertiesPanel;

    private JButton start;
    private JButton filepath;

    private JFileChooser fileChooser;
    public JTable tableHistory;
    public JTable tableFilter;
    public JTable tableSeek;
    //    private String[] tableRow;
    private JTabbedPane tabbedPane;
    private JTextField filePathField = new JTextField();

    private JCheckBox filter;
    private JCheckBox seek;

    private JPanel filterTabPanel;
    private JPanel seekTabPanel;
    private JPanel historyTabPanel;
    private DefaultTableModel dtm;
    private DefaultTableModel dtmFilt;
    private DefaultTableModel dtmSeek;
    private Vector<Vector<Object>> historyTableVector = new Vector<>();
    private Vector<Vector<Object>> filterTableVector = new Vector<>();
    private Vector<Vector<Object>> seekTableVector = new Vector<>();
    private Vector<Object> historyTableRowVector;
    private Vector<Object> filterTableRowVector;
    private Vector<Object> seekTableRowVector;
    private Vector<Object> historyColVector = new Vector<>();
    private Vector<Object> seekColVector = new Vector<>();
    private Vector<Object> filterColVector = new Vector<>();

    public W_HistoryReader() throws HeadlessException {

        // Устанавливаем заголовок окна
        super("History reader");

        // Устанавливаем размер окна (ширина, высота)
        setSize(1600, 700);

        // Устанавливаем операцию при закрытии окна
        // EXIT_ON_CLOSE: при закрытии окна завершается вся программа
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Центрируем окно на экране (необязательно)
        setLocationRelativeTo(null);

        buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
        tabbedPane = new JTabbedPane();
        tableHistory = new JTable();
        tableFilter = new JTable();
        tableSeek = new JTable();
        propertiesPanel = new JPanel();
        filterTabPanel = new JPanel();
        filterTabPanel.setLayout(new GridBagLayout());
        seekTabPanel = new JPanel();
        seekTabPanel.setLayout(new GridBagLayout());
        historyTabPanel = new JPanel();
        historyTabPanel.setLayout(new GridBagLayout());
//        dtm = (DefaultTableModel) tableHistory.getModel();
        dtmFilt = (DefaultTableModel) tableFilter.getModel();


        GridBagConstraints searchConstr = new GridBagConstraints();
        searchConstr.gridx = 0;
        searchConstr.gridy = 0;
        GridBagConstraints tableConstr = new GridBagConstraints();
        tableConstr.gridx = 0;
        tableConstr.gridy = 1;
        tableConstr.fill = GridBagConstraints.BOTH;
        tableConstr.weighty = 1;
        tableConstr.weightx = 1;

        ActionListener buttonsListener = new ButtonsListener();

        ItemListener itemListener = new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                Object source = e.getSource();
                boolean isSelected = (e.getStateChange() == ItemEvent.SELECTED);

                if (source == filter) {
                    System.out.println("Чекбокс фильтр " + isSelected);
                    HistoryReader.fillTheTables();
                }

                if (source == seek) {
                    System.out.println("Чекбокс следить " + isSelected);
                    HistoryReader.fillTheTables();
                }
            }
        };


        JScrollPane jScrollPaneHistory = new JScrollPane();
        JScrollPane jScrollPaneFilter = new JScrollPane();
        JScrollPane jScrollPaneSeek = new JScrollPane();
//        JScrollPane jScrollPaneTabs = new JScrollPane();
        filterTabPanel.add(jScrollPaneFilter, tableConstr);
        seekTabPanel.add(jScrollPaneSeek, tableConstr);
        historyTabPanel.add(jScrollPaneHistory, tableConstr);
//        tabbedPane.addTab("History", jScrollPaneHistory);
        tabbedPane.addTab("History", historyTabPanel);
//        tabbedPane.addTab("Filter", jScrollPaneFilter);
//        tabbedPane.addTab("Filter", filterPanel);
        tabbedPane.addTab("Filter", filterTabPanel);
        tabbedPane.add("Seek", seekTabPanel);
        tabbedPane.addTab("Properties", propertiesPanel);


        jScrollPaneHistory.add(tableHistory);
        jScrollPaneFilter.add(tableFilter);
        jScrollPaneSeek.add(tableSeek);

        jScrollPaneHistory.setViewportView(tableHistory);
        jScrollPaneFilter.setViewportView(tableFilter);
        jScrollPaneSeek.setViewportView(tableSeek);

        getContentPane().add(BorderLayout.EAST, buttonsPanel);
        getContentPane().add(tabbedPane);


        start = new JButton("Обновить");
        start.setActionCommand("start");

        start.addActionListener(buttonsListener);
        start.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonsPanel.add(start);
        buttonsPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        filter = new JCheckBox("Фильтр");
        filter.setAlignmentX(Component.CENTER_ALIGNMENT);
        filter.addItemListener(itemListener);
        buttonsPanel.add(filter);
        buttonsPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        seek = new JCheckBox("Следить");
        seek.setAlignmentX(Component.CENTER_ALIGNMENT);
        seek.addItemListener(itemListener);
        buttonsPanel.add(seek);
        buttonsPanel.add(Box.createVerticalGlue());

        filepath = new JButton("Choose file");
        filepath.setActionCommand("ChooseFile");
        filepath.addActionListener(buttonsListener);
        filePathField.setPreferredSize(new Dimension(500, 27));
        propertiesPanel.add(filePathField);
        propertiesPanel.add(filepath);

        filterColVector = new Vector<>();
        filterColVector.add("Поле");
        filterColVector.add("Выбрать");
//        DefaultTableModel dtm = (DefaultTableModel) tableHistory.getModel();
        dtmFilt = new DefaultTableModel(filterColVector, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) {
                    return super.getColumnClass(columnIndex);
                } else if (columnIndex == 1) {
                    return Boolean.class;
                }
                return super.getColumnClass(columnIndex);
            }
        };

        tableFilter.setModel(dtmFilt);

        seekColVector = new Vector<>();
        seekColVector.add("Поле");
        seekColVector.add("Выбрать");

        dtmSeek = new DefaultTableModel(seekColVector, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) {
                    return super.getColumnClass(columnIndex);
                } else if (columnIndex == 1) {
                    return Boolean.class;
                }
                return super.getColumnClass(columnIndex);
            }
        };

        tableSeek.setModel(dtmSeek);

        historyColVector = new Vector<>();
        historyColVector.add("Действие");
        historyColVector.add("Поле");
        historyColVector.add("До");
        historyColVector.add("После");
        historyColVector.add("Фильтр");
        historyColVector.add("Следить");


//        dtm = new DefaultTableModel(new Object[]{"Действие", "Поле", "До", "После", "Фильтр", "Следить"}, 0) {
        dtm = new DefaultTableModel(historyColVector, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex <= 3) {
                    return super.getColumnClass(columnIndex);
                } else if (columnIndex == 4 || columnIndex == 5) {
                    return Boolean.class;
                }
                return super.getColumnClass(columnIndex);
            }
        };


        tableHistory.setModel(dtm);
        tableHistory.setRowHeight(20);

        tableHistory.getColumnModel().getColumn(0).setPreferredWidth(200);
        tableHistory.getColumnModel().getColumn(1).setPreferredWidth(500);
        tableHistory.getColumnModel().getColumn(2).setPreferredWidth(400);
        tableHistory.getColumnModel().getColumn(3).setPreferredWidth(400);

        dtmFilt.addTableModelListener(e -> {
            int checkboxColumnIndex = 1;
            if (e.getType() == TableModelEvent.UPDATE) {
                int row = e.getFirstRow();
                int column = e.getColumn();

                if (column == checkboxColumnIndex) {
                    TableModel model = (TableModel) e.getSource();
                    Boolean isChecked = (Boolean) model.getValueAt(row, column);
                    if (Boolean.TRUE.equals(isChecked)) {
                        System.out.println("Чекбокс установлен в строке: " + row);
                        HistoryReader.correctFilter((String) model.getValueAt(row, 0), true);
                        HistoryReader.rewriteTableHistory();
                        // Здесь ваша логика при включении
                    } else {
                        System.out.println("Чекбокс снят в строке: " + row);
                        HistoryReader.correctFilter((String) model.getValueAt(row, 0), false);
                        HistoryReader.rewriteTableHistory();
                        // Здесь ваша логика при выключении
                    }
                }
            }
        });

        dtmSeek.addTableModelListener(e -> {
            int checkboxColumnIndex = 1;
            if (e.getType() == TableModelEvent.UPDATE) {
                int row = e.getFirstRow();
                int column = e.getColumn();

                if (column == checkboxColumnIndex) {
                    TableModel model = (TableModel) e.getSource();
                    Boolean isChecked = (Boolean) model.getValueAt(row, column);
                    if (Boolean.TRUE.equals(isChecked)) {
                        System.out.println("Чекбокс установлен в строке: " + row);
                        HistoryReader.correctSeek((String) model.getValueAt(row, 0), true);
                        HistoryReader.rewriteTableHistory();
                        // Здесь ваша логика при включении
                    } else {
                        System.out.println("Чекбокс снят в строке: " + row);
                        HistoryReader.correctSeek((String) model.getValueAt(row, 0), false);
                        HistoryReader.rewriteTableHistory();
                        // Здесь ваша логика при выключении
                    }
                }
            }
        });

        dtm.addTableModelListener(e -> {
            int checkboxFilterColumnIndex = 4;
            int checkboxSeekColumnIndex = 5;
            if (e.getType() == TableModelEvent.UPDATE) {
                int row = e.getFirstRow();
                int column = e.getColumn();

                if (column == checkboxFilterColumnIndex) {
                    TableModel model = (TableModel) e.getSource();
                    Boolean isChecked = (Boolean) model.getValueAt(row, column);
                    if (Boolean.TRUE.equals(isChecked)) {
                        System.out.println("Чекбокс Фильтр установлен в строке: " + row);
                        HistoryReader.correctFilter((String) model.getValueAt(row, 1), true);
                        HistoryReader.rewriteFilterTable();
                        HistoryReader.rewriteTableHistory();
                    } else {
                        System.out.println("Чекбокс Фильтр снят в строке: " + row);
                        HistoryReader.correctFilter((String) model.getValueAt(row, 1), false);
                        HistoryReader.rewriteFilterTable();
                        HistoryReader.rewriteTableHistory();
                    }
                }

                if (column == checkboxSeekColumnIndex) {
                    TableModel model = (TableModel) e.getSource();
                    Boolean isChecked = (Boolean) model.getValueAt(row, column);
                    if (Boolean.TRUE.equals(isChecked)) {
                        System.out.println("Чекбокс Следить установлен в строке: " + row);
                        HistoryReader.correctSeek((String) model.getValueAt(row, 1), true);
                        HistoryReader.rewriteSeekTable();
                        HistoryReader.rewriteTableHistory();
                    } else {
                        System.out.println("Чекбокс Следить снят в строке: " + row);
                        HistoryReader.correctSeek((String) model.getValueAt(row, 1), false);
                        HistoryReader.rewriteSeekTable();
                        HistoryReader.rewriteTableHistory();
                    }
                }
            }
        });

        InputMap inputMapHistory = historyTabPanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        InputMap inputMapFilter = filterTabPanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        InputMap inputMapSeek = seekTabPanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);

        KeyStroke keyStroke = KeyStroke.getKeyStroke("control F");
        inputMapHistory.put(keyStroke, "findAction");
        inputMapFilter.put(keyStroke, "findAction");
        inputMapSeek.put(keyStroke, "findAction");

        ActionMap actionMapHistory = historyTabPanel.getActionMap();
        ActionMap actionMapFilter = filterTabPanel.getActionMap();
        ActionMap actionMapSeek = seekTabPanel.getActionMap();

        actionMapHistory.put("findAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Start searching!!!");

                W_Search windowSearch = new W_Search(tableHistory, "History");
                windowSearch.setVisible(true);

//                searchHistoryField.requestFocusInWindow();

//                tableHistory.setRowSelectionInterval(98,100);
//                tableHistory.scrollRectToVisible(tableHistory.getCellRect(98, 1, true));
//                tableHistory.addRowSelectionInterval(105, 106);
//                tableHistory.addRowSelectionInterval(108, 110);
//                tableHistory.addRowSelectionInterval(125, 125);
            }
        });

        actionMapFilter.put("findAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Start searching!!!");

                W_Search windowSearch = new W_Search(tableFilter, "Filter");
                windowSearch.setVisible(true);

//                searchHistoryField.requestFocusInWindow();

//                tableHistory.setRowSelectionInterval(98,100);
//                tableHistory.scrollRectToVisible(tableHistory.getCellRect(98, 1, true));
//                tableHistory.addRowSelectionInterval(105, 106);
//                tableHistory.addRowSelectionInterval(108, 110);
//                tableHistory.addRowSelectionInterval(125, 125);
            }
        });

        actionMapSeek.put("findAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Start searching!!!");

                W_Search windowSearch = new W_Search(tableSeek, "Seek");
                windowSearch.setVisible(true);

//                searchHistoryField.requestFocusInWindow();

//                tableHistory.setRowSelectionInterval(98,100);
//                tableHistory.scrollRectToVisible(tableHistory.getCellRect(98, 1, true));
//                tableHistory.addRowSelectionInterval(105, 106);
//                tableHistory.addRowSelectionInterval(108, 110);
//                tableHistory.addRowSelectionInterval(125, 125);
            }
        });
    }

    private class ButtonsListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            if (command.equals("start") && !filePathField.getText().isEmpty()) {
                refreshAll();
            } else if (command.equals("ChooseFile")) {
                chooseFile();
            } else if (command.equals("clearFilter")) {
                HistoryReader.goClearFilter();
            }
        }
    }

    private void chooseFile() {
        fileChooser = new JFileChooser();
        int returnValue = fileChooser.showOpenDialog(null);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            filePathField.setText(selectedFile.getAbsolutePath());
        }
    }

    public DefaultTableModel getDtm() {
        return dtm;
    }

    public DefaultTableModel getDtmFilt() {
        return dtmFilt;
    }

    public DefaultTableModel getDtmSeek() {
        return dtmSeek;
    }

    public void clearHistoryVector() {
        historyTableVector.clear();
    }

    public void clearFilterVector() {
        filterTableVector.clear();
    }

    public void clearSeekVector() {
        seekTableVector.clear();
    }

    public void addHistoryTableRow(String val1, String val2, String val3, String val4) {
        val1 = val1.trim();
        val2 = val2.trim();
        val3 = val3.trim();
        val4 = val4.trim();

        boolean filter = HistoryReader.getFilterKeyValue(val2);
        boolean seek = HistoryReader.getSeekKeyValue(val2);

        historyTableRowVector = new Vector<>();
        historyTableRowVector.add(val1);
        historyTableRowVector.add(val2);
        historyTableRowVector.add(val3);
        historyTableRowVector.add(val4);
        historyTableRowVector.add(filter);
        historyTableRowVector.add(seek);

        historyTableVector.add(historyTableRowVector);

    }

    public void addFilterTableRow(String val1, boolean val2) {
        val1 = val1.trim();

        filterTableRowVector = new Vector<>();
        filterTableRowVector.add(val1);
        filterTableRowVector.add(val2);

        filterTableVector.add(filterTableRowVector);

    }

    public void addSeekTableRow(String val1, boolean val2) {
        val1 = val1.trim();

        seekTableRowVector = new Vector<>();
        seekTableRowVector.add(val1);
        seekTableRowVector.add(val2);

        seekTableVector.add(seekTableRowVector);

    }

    public void insertVectorHistoryInTable() {
        dtm.setDataVector(historyTableVector, historyColVector);
    }

    public void insertVectorFilterInTable() {
        dtmFilt.setDataVector(filterTableVector, filterColVector);
    }

    public void insertVectorSeekInTable() {
        dtmSeek.setDataVector(seekTableVector, seekColVector);
    }

    private void refreshAll() {
        HistoryReader.parseFile(filePathField.getText());
        HistoryReader.fillTheTables();
    }

    public boolean getFiltercheckBox() {
        return filter.isSelected();
    }

    public boolean getSeekCheckBox(){
        return seek.isSelected();
    }
}
