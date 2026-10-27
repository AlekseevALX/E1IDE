package com.e1ide;

import com.google.gson.Gson;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.List;

public class E1IDE extends JFrame {

private JPanel buttonsPanel;
private JButton historyReader;

    public static void main(String[] args) {
//        if (!MainClass.isPropertiesLoaded()) MainClass.loadProperties();
        E1IDE mainWindow = new E1IDE();
        mainWindow.setVisible(true);
//        launch();
    }

    public E1IDE() {
        super ("E1IDE");
        // Устанавливаем размер окна (ширина, высота)
        setSize(500, 300);

        // Устанавливаем операцию при закрытии окна
        // EXIT_ON_CLOSE: при закрытии окна завершается вся программа
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Центрируем окно на экране (необязательно)
        setLocationRelativeTo(null);
        buttonsPanel = new JPanel();
        getContentPane().add(BorderLayout.NORTH, buttonsPanel);

        historyReader = new JButton("History reader");
        historyReader.setActionCommand("History");
        ActionListener startListener = new ButtonsListener();
        historyReader.addActionListener(startListener);
        buttonsPanel.add(historyReader);

    }

    private static class ButtonsListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            if (command.equals("History")) {
                String[] args = new String[0];
                HistoryReader.main(args);
            }
        }
    }
}
