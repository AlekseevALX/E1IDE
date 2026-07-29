package com.e1ide;

import com.e1ide.windows.W_HistoryReader;
import com.google.gson.Gson;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.List;

public class HistoryReader extends JFrame {
    //Исправить:
    // добавить возможность включить/отключить фильтр не сбрасывая его
    // поправить формат даты
    // добавить события присоединения файлов
    // добавить поиск по автору записи и дате и части даты
    // кнопка сбросить поиск в фильтре
    // кнопка отдельно применить фильтр - без нее фильтр не должен применяться (продолжение пункта 1)

    //    private ArrayList<Calendar> dates = new ArrayList<>();
    private static ArrayList<String> evIds = new ArrayList<>();
    private static HashMap<String, Event> events = new HashMap<>();
    private static ArrayList<Event> eventsall = new ArrayList<>();
    private static AllFields allFields = new AllFields();
    private static HashMap<String, Boolean> filter = new HashMap<>();
    private static DefaultTableModel dtm;
    private static DefaultTableModel dtmFilt;
    public static W_HistoryReader window = new W_HistoryReader();


    // Конструктор для создания окна
    public HistoryReader() {

    }

    public static void main(String[] args) {
        // Создаём экземпляр нашего окна
//        HistoryReader window = new HistoryReader();
        dtm = window.getDtm();
        dtmFilt = window.getDtmFilt();
        // Делаем окно видимым
        window.setVisible(true);
    }

    public static void readHistory(String filePathField) {

        Calendar date;
        String eventString;
        Gson g = new Gson();
        Event event;

//        dates.clear();
        evIds.clear();

        String[] spltStr;
        String evId;
        String author;
        String docID;

        List<String> listStr = FileReader.readAllLines(filePathField);

        if (listStr == null) return;

        for (String s : listStr) {
            if (s.isEmpty()) continue;
//            spltStr = s.split("#&#");
            spltStr = s.split("#=");
//            date = ParseDate(spltStr[2]);
            date = ParseDate(spltStr[2]);
//            evId = spltStr[0];
            evId = spltStr[4];
//            author = spltStr[1];
            author = spltStr[5];
//            eventString = spltStr[3];
            docID = spltStr[0];
            eventString = spltStr[spltStr.length - 1];
            eventString = eventString.substring(1, eventString.length() - 1);
            event = g.fromJson(eventString, Event.class);
            event.setAuthor(author);
            event.setDate(date);
            event.setDocID(docID);
            evIds.add(evId);
            events.put(evId, event);
            eventsall.add(event);
        }

//        ParsingDocMassive.startSearching(eventsall);

        fillTheTables(); //D-D

    }

    private static void fillTheTables() {

        refreshFilterCollection();
        dtm.setRowCount(0);
        window.tableHistory.setModel(dtm);
        dtmFilt.setRowCount(0);

        ArrayList<String> fields;

        fillTheTableHistory();

        fields = allFields.getFields();

        if (!fields.isEmpty()) {
            for (String field : fields) {
                if (!filter.containsKey(field)) {
                    filter.put(field, false);
                }
            }
            rewriteFilterTable();
        }
    }

    private static void fillTheTableHistory() {
//        DefaultTableModel dtm = (DefaultTableModel) tableHistory.getModel();
        boolean eventTitleAdded;
        boolean showAll;
        ArrayList<String> filterFields = new ArrayList<>();
        String search = window.getSearchHistoryField();
        showAll = checkIfFilterAll();

        refreshFilterCollection();

        dtm.setRowCount(0);

        if (!showAll) {
            for (Map.Entry<String, Boolean> entry : filter.entrySet()) {
                if (entry.getValue()) {
                    filterFields.add(entry.getKey());
                }
            }
        }

        for (String id : evIds) {

            eventTitleAdded = false;

//            Event ev = events.get(cal);
            Event ev = events.get(id);

            Event.Document doc = ev.Document;

            if (doc != null) {
                List<Event.RecAddDoc> recAddDoc = doc.add;

                for (Event.RecAddDoc r : recAddDoc) {
                    if ((showAll && search.isEmpty()) || fieldMustPrinted(filterFields, "Добавлено", r.key, "nemo my name", r.val, search)) {
                        if (!eventTitleAdded) {
                            addEventTitle(ev.getDate().getTime() + " ", ev.getAuthor());
                            eventTitleAdded = true;
                        }

                        window.addHistoryTableRow("Добавлено", r.key, "", r.val);
                        allFields.addNewField(r.key);
                    }
                }

                List<Event.RecChangeDoc> recChangeDoc = doc.change;

                for (Event.RecChangeDoc r : recChangeDoc) {
                    if ((showAll && search.isEmpty()) || fieldMustPrinted(filterFields, "Изменено", r.key, r.old, r.New, search)) {
                        if (!eventTitleAdded) {
                            addEventTitle(ev.getDate().getTime() + " ", ev.getAuthor());
                            eventTitleAdded = true;
                        }
                        window.addHistoryTableRow("Изменено", r.key, r.old, r.New);
                        allFields.addNewField(r.key);
                    }
                }

                List<Event.RecDeleteDoc> recDeleteDoc = doc.delete;

                for (Event.RecDeleteDoc r : recDeleteDoc) {
                    if ((showAll && search.isEmpty()) || fieldMustPrinted(filterFields, "Удалено", r.key, r.val, "nemo my name", search)) {
                        if (!eventTitleAdded) {
                            addEventTitle(ev.getDate().getTime() + " ", ev.getAuthor());
                            eventTitleAdded = true;
                        }
                        window.addHistoryTableRow("Удалено", r.key, r.val, "");
                        allFields.addNewField(r.key);
                    }
                }
            }

            Event.Processes proc = ev.Processes;

            if (proc != null) {
                List<Event.RecAddProc> recAddProc = proc.add;

                for (Event.RecAddProc r : recAddProc) {
                    if ((showAll && search.isEmpty()) || fieldMustPrinted(filterFields, "Добавлено", "Маршрут", "nemo my name", r.text, search)) {
                        if (!eventTitleAdded) {
                            addEventTitle(ev.getDate().getTime() + " ", ev.getAuthor());
                            eventTitleAdded = true;
                        }
                        window.addHistoryTableRow("Добавлено", "Маршрут", "", r.text);
                        allFields.addNewField("Маршрут");
                    }
                }
            }


            Event.DocumentLinks links = ev.DocumentLinks;

            if (links != null) {
                List<Event.RecAddLink> recAddLink = links.add;

                for (Event.RecAddLink r : recAddLink) {
                    if ((showAll && search.isEmpty()) || fieldMustPrinted(filterFields, "Добавлено", "Прикреплена ссылка на документ", "nemo my name", r.key, search)) {
                        if (!eventTitleAdded) {
                            addEventTitle(ev.getDate().getTime() + " ", ev.getAuthor());
                            eventTitleAdded = true;
                        }
                        window.addHistoryTableRow("Добавлено", "Прикреплена ссылка на документ", "", r.key);
                        allFields.addNewField("Прикреплена ссылка на документ");
                    }
                }

                List<Event.RecDelLink> recDelLink = links.delete;

                for (Event.RecDelLink r : recDelLink) {
                    if ((showAll && search.isEmpty()) || fieldMustPrinted(filterFields, "Удалено", "Удалена ссылка на документ", r.key, "nemo my name", search)) {
                        if (!eventTitleAdded) {
                            addEventTitle(ev.getDate().getTime() + " ", ev.getAuthor());
                            eventTitleAdded = true;
                        }
                        window.addHistoryTableRow("Удалено", "Удалена ссылка на документ", r.key, "");
                        allFields.addNewField("Удалена ссылка на документ");
                    }
                }
            }
        }
    }

    private static void addEventTitle(String val1, String val2) {
        val1 = val1.trim();
        val2 = val2.trim();
        window.addHistoryTableRow("", "", "", "");
        window.addHistoryTableRow(val1, val2, "", "");
    }

    private static boolean fieldMustPrinted(ArrayList<String> filterFields, String act, String key, String old, String New, String search) {

        if (filterFields.isEmpty() && search.isEmpty()) return true;

        if (search.isEmpty()) {
            return filterFields.contains(key);
        }

        boolean sAct = act.toLowerCase().contains(search.toLowerCase());
        boolean sKey = key.toLowerCase().contains(search.toLowerCase());
        boolean sOld = old.toLowerCase().contains(search.toLowerCase());
        boolean sNew = New.toLowerCase().contains(search.toLowerCase());

        if (filterFields.isEmpty()) {
            return sAct || sKey || sOld || sNew;
        }

        return filterFields.contains(key) && (sAct || sKey || sOld || sNew);
    }

    static void addFilterTableRow(String field, boolean val) {
        dtmFilt.addRow(new Object[]{field, val});
    }

    private static boolean checkIfFilterAll() {

        int countCheck = 0;

        for (Map.Entry<String, Boolean> entry : filter.entrySet()) {
            if (entry.getValue()) countCheck++;
        }

        return countCheck == 0 || countCheck == filter.size();
    }



    private static void rewriteFilterTable() {
        String srch = window.getSearchFilterField();
        dtmFilt.setRowCount(0);
        for (Map.Entry<String, Boolean> entry : filter.entrySet()) {
            if (!srch.isEmpty() && entry.getKey().toLowerCase().contains(srch.toLowerCase())) {
                addFilterTableRow(entry.getKey(), entry.getValue());
            } else if (srch.isEmpty()) {
                addFilterTableRow(entry.getKey(), entry.getValue());
            }
        }
    }

    public static void searchInFilter() {
        refreshFilterCollection();
        rewriteFilterTable();
    }

    private static void refreshFilterCollection() {
        for (int i = 0; i < dtmFilt.getRowCount(); i++) {
            filter.put((String) dtmFilt.getValueAt(i, 0), (boolean) dtmFilt.getValueAt(i, 1));
        }
    }

    public static void goClearFilter() {
        filter.replaceAll((k, v) -> false);

        rewriteFilterTable();
    }

    public static void searchInHistory() {
        fillTheTableHistory();
    }

    static Calendar ParseDate(String s) {

        int dateCorrection = 3;
        s = s.trim();
        int hour = Integer.parseInt(s.substring(11, 13));
        hour += dateCorrection;
        int minute = Integer.parseInt(s.substring(14, 16));
        int second = Integer.parseInt(s.substring(17, 19));

        int month = Integer.parseInt(s.substring(5, 7));
        int date = Integer.parseInt(s.substring(8, 10));
        int year = Integer.parseInt(s.substring(0, 4));

        GregorianCalendar calendar = new GregorianCalendar(); ///.set(year, month, date, hour, minute, second);
        calendar.set(year, month - 1, date, hour, minute, second);

        return calendar;
    }

    private static class AllFields {
        private ArrayList<String> fields = new ArrayList<String>();

        public void addNewField(String fieldName) {
            if (!fields.contains(fieldName)) {
                fields.add(fieldName);
            }
        }

        public ArrayList<String> getFields() {
            return fields;
        }
    }
}

