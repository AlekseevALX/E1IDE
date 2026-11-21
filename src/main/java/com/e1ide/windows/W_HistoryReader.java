package com.e1ide.windows;

import com.e1ide.HistoryReader;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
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
    private JPanel filterSearchPanel;
    private JPanel historySearchPanel;
    private JButton start;
    private JButton filepath;
    private JButton searchFilter;
    private JButton clearFilter;
    private JButton searchHistory;
    private JFileChooser fileChooser;
    public JTable tableHistory;
    public JTable tableFilter;
    //    private String[] tableRow;
    private JTabbedPane tabbedPane;
    private JTextField filePathField = new JTextField();
    private JTextField searchFilterField;
    private JTextField searchHistoryField;
    private JCheckBox filter;
    private JCheckBox seek;

    private JPanel filterTabPanel;
    private JPanel historyTabPanel;
    private DefaultTableModel dtm;
    private DefaultTableModel dtmFilt;
    private Vector<Vector<Object>> historyTableVector = new Vector<>();
    private Vector<Object> historyTableRowVector;
    private Vector<Object> historyColVector = new Vector<>();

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
        propertiesPanel = new JPanel();
        filterSearchPanel = new JPanel();
        historySearchPanel = new JPanel();
        filterTabPanel = new JPanel();
        filterTabPanel.setLayout(new GridBagLayout());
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
                }

                if (source == seek) {
                    System.out.println("Чекбокс следить " + isSelected);
                }
            }
        };

        searchFilterField = new JTextField();
        searchFilterField.setPreferredSize(new Dimension(800, 27));
        searchHistoryField = new JTextField();
        searchHistoryField.setPreferredSize(new Dimension(800, 27));
//        searchFilter = new JButton();
        searchFilter = new JButton("Search");
        searchHistory = new JButton("Search");
        clearFilter = new JButton("Clear");
        clearFilter.setActionCommand("clearFilter");
        clearFilter.addActionListener(buttonsListener);
        searchFilter.setActionCommand("searchInFilter");
        searchFilter.addActionListener(buttonsListener);
        searchHistory.setActionCommand("searchInHistory");
        searchHistory.addActionListener(buttonsListener);
        filterSearchPanel.add(searchFilterField);
        filterSearchPanel.add(searchFilter);
        filterSearchPanel.add(clearFilter);
        historySearchPanel.add(searchHistoryField);
        historySearchPanel.add(searchHistory);
        filterTabPanel.add(filterSearchPanel, searchConstr);
        historyTabPanel.add(historySearchPanel, searchConstr);

        JScrollPane jScrollPaneHistory = new JScrollPane();
        JScrollPane jScrollPaneFilter = new JScrollPane();
//        JScrollPane jScrollPaneTabs = new JScrollPane();
        filterTabPanel.add(jScrollPaneFilter, tableConstr);
        historyTabPanel.add(jScrollPaneHistory, tableConstr);
//        tabbedPane.addTab("History", jScrollPaneHistory);
        tabbedPane.addTab("History", historyTabPanel);
//        tabbedPane.addTab("Filter", jScrollPaneFilter);
//        tabbedPane.addTab("Filter", filterPanel);
        tabbedPane.addTab("Filter", filterTabPanel);
        tabbedPane.addTab("Properties", propertiesPanel);


        jScrollPaneHistory.add(tableHistory);
        jScrollPaneFilter.add(tableFilter);

        jScrollPaneHistory.setViewportView(tableHistory);
        jScrollPaneFilter.setViewportView(tableFilter);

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


//        DefaultTableModel dtm = (DefaultTableModel) tableHistory.getModel();
        dtmFilt = new DefaultTableModel(new Object[]{"Поле", "Выбрать"}, 0) {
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

        InputMap inputMap = historyTabPanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);

        KeyStroke keyStroke = KeyStroke.getKeyStroke("control F");
        inputMap.put(keyStroke, "findAction");

        ActionMap actionMap = historyTabPanel.getActionMap();

        actionMap.put("findAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Start searching!!!");

                W_Search windowSearch = new W_Search(tableHistory);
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
            } else if (command.equals("searchInFilter")) {
                HistoryReader.searchInFilter();
            } else if (command.equals("clearFilter")) {
                HistoryReader.goClearFilter();
            } else if (command.equals("searchInHistory")) {
                HistoryReader.searchInHistory();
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

    public String getSearchHistoryField() {
        return searchHistoryField.getText();
    }

    public String getSearchFilterField() {
        return searchFilterField.getText();
    }

    public void clearHistoryVector() {
        historyTableVector.clear();
    }

    public void addHistoryTableRow(String val1, String val2, String val3, String val4) {
        val1 = val1.trim();
        val2 = val2.trim();
        val3 = val3.trim();
        val4 = val4.trim();

//        String[] tr = new String[4];
//        tr[0] = val1;
//        tr[1] = val2;
//        tr[2] = val3;
//        tr[3] = val4;
//        dtm.addRow(tr);

        historyTableRowVector = new Vector<>();
        historyTableRowVector.add(val1);
        historyTableRowVector.add(val2);
        historyTableRowVector.add(val3);
        historyTableRowVector.add(val4);

        historyTableVector.add(historyTableRowVector);

    }

    public void insertVectorHistoryInTable() {
//        dtm.setRowCount(0);
        dtm.setDataVector(historyTableVector, historyColVector);
    }

    private void refreshAll() {
        HistoryReader.parseFile(filePathField.getText());
        HistoryReader.fillTheTables();
        HistoryReader.refreshFilterCollection();
    }
}
