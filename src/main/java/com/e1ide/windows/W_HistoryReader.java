package com.e1ide.windows;

import com.e1ide.HistoryReader;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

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

    private JPanel filterTabPanel;
    private JPanel historyTabPanel;
    private DefaultTableModel dtm;
    private DefaultTableModel dtmFilt;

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
        dtm = (DefaultTableModel) tableHistory.getModel();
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

        ActionListener buttonsListener = new W_HistoryReader.ButtonsListener();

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


        start = new JButton("Read history");
        start.setActionCommand("start");

        start.addActionListener(buttonsListener);
        buttonsPanel.add(start);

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

        dtm.addColumn("Действие");
        dtm.addColumn("Поле");
        dtm.addColumn("До");
        dtm.addColumn("После");
        tableHistory.setRowHeight(20);


        tableHistory.getColumnModel().getColumn(0).setPreferredWidth(200);
        tableHistory.getColumnModel().getColumn(1).setPreferredWidth(500);
        tableHistory.getColumnModel().getColumn(2).setPreferredWidth(400);
        tableHistory.getColumnModel().getColumn(3).setPreferredWidth(400);
    }

    private class ButtonsListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            if (command.equals("start") && !filePathField.getText().isEmpty()) {
                HistoryReader.readHistory(filePathField.getText());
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

    public DefaultTableModel getDtm(){
        return dtm;
    }

    public DefaultTableModel getDtmFilt(){
        return dtmFilt;
    }

    public String getSearchHistoryField() {
        return searchHistoryField.getText();
    }

    public String getSearchFilterField(){
        return searchFilterField.getText();
    }

    public void addHistoryTableRow(String val1, String val2, String val3, String val4) {
        val1 = val1.trim();
        val2 = val2.trim();
        val3 = val3.trim();
        val4 = val4.trim();

        String[] tr = new String[4];
        tr[0] = val1;
        tr[1] = val2;
        tr[2] = val3;
        tr[3] = val4;
        dtm.addRow(tr);
    }
}
