package com.e1ide.windows;

import com.e1ide.HistoryReader;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class W_Search extends JFrame {
    private JPanel SearchPanel;
    private JTextField SearchField;
    private JButton up;
    private JButton down;

    public W_Search(JTable table) throws HeadlessException {
        super("Search");
        setSize(1000, 80);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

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
    }

    private class ButtonsListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            if (command.equals("up")) {
                System.out.println("UP");
            }

            if (command.equals("down")) {
                System.out.println("DOWN");
            }
        }
    }
}
