package com.e1ide;

import com.e1ide.windows.W_HistoryReader;
import com.google.gson.Gson;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.*;
import java.util.List;

public class HistoryReader extends JFrame {


    private static ArrayList<String> evIds = new ArrayList<>();
    private static ArrayList<Event> eventsall = new ArrayList<>();
    private static AllFields allFields = new AllFields();
    private static HashMap<String, Boolean> filter = new HashMap<>();
    private static HashMap<String, Boolean> seek = new HashMap<>();
    //    private static DefaultTableModel dtmFilt;
//    private static DefaultTableModel dtmSeek;
    public static W_HistoryReader window = new W_HistoryReader();
    private static HistoryChronology chron;

    // Конструктор для создания окна
    public HistoryReader() {

    }

    public static boolean getFilterKeyValue(String key) {
        return filter.getOrDefault(key, false);
    }

    public static boolean getSeekKeyValue(String key) {
        return seek.getOrDefault(key, false);
    }

    public static void main(String[] args) {
        // Создаём экземпляр нашего окна
//        HistoryReader window = new HistoryReader();
//        dtm = window.getDtm();
//        dtmFilt = window.getDtmFilt();
//        dtmSeek = window.getDtmSeek();
        // Делаем окно видимым
        window.setVisible(true);
    }

    public static void parseFile(String filePathField) {

        Calendar date;
        String eventString;
        Gson g = new Gson();
        Event event;

//        dates.clear();
        evIds.clear();
        eventsall.clear();
        filter.clear();
        seek.clear();

        String[] spltStr;
        String evId;
        String author;
        String docID = "";

        List<String> listStr = FileReader.readAllLines(filePathField);

        if (listStr == null) return;

        for (String s : listStr) {
            if (s.isEmpty()) continue;
//            spltStr = s.split("#&#");
            spltStr = s.split("#="); //pupupu

            if (docID.isEmpty()) {
                docID = spltStr[0].trim();
            }

            if (!docID.equals(spltStr[0].trim())) continue;

//            date = ParseDate(spltStr[2]);
            date = ParseDate(spltStr[2].trim());
//            evId = spltStr[0];
            evId = spltStr[4].trim();
//            evId = evId.replace("\"", "").trim();
//            author = spltStr[1];
            author = spltStr[5].trim();
//            eventString = spltStr[3];


            eventString = spltStr[spltStr.length - 1].trim();
            eventString = eventString.substring(1, eventString.length() - 1);
            event = g.fromJson(eventString, Event.class);
            event.setAuthor(author);
            event.setDate(date);
            event.setDocID(docID);
            event.setEvID(Integer.parseInt(evId));
            evIds.add(evId);
//            events.put(evId, event);
            eventsall.add(event);
        }

//        ParsingDocMassive.startSearching(eventsall); //DO NOT DELETE!

    }

    public static void fillTheObjectHistoryChronology() {
        chron = new HistoryChronology(allFields.getFields());

//        for (Event ev : eventsall) {
        for (int i = eventsall.size() - 1; i >= 0; i--) {
            Event ev = eventsall.get(i);

            Event.Document doc = ev.Document;

            if (doc != null) {
                List<Event.RecAddDoc> recAddDoc = doc.add;

                for (Event.RecAddDoc r : recAddDoc) {
                    chron.correctCurrentStateField(r.key, r.val);
                }

                List<Event.RecChangeDoc> recChangeDoc = doc.change;

                for (Event.RecChangeDoc r : recChangeDoc) {
                    chron.correctCurrentStateField(r.key, r.New);
                }

                List<Event.RecDeleteDoc> recDeleteDoc = doc.delete;

                for (Event.RecDeleteDoc r : recDeleteDoc) {
                    chron.correctCurrentStateField(r.key, "");
                }
            }

//            Event.Processes proc = ev.Processes;
//
//            if (proc != null) {
//                List<Event.RecAddProc> recAddProc = proc.add;
//
//                for (Event.RecAddProc r : recAddProc) {
//                    chron.correctCurrentStateField("Маршрут", r.text);
//                }
//            }

//            Event.DocumentLinks links = ev.DocumentLinks;
//
//            if (links != null) {
//                List<Event.RecAddLink> recAddLink = links.add;
//
//                for (Event.RecAddLink r : recAddLink) {
//                    chron.correctCurrentStateField("Прикреплена ссылка на документ", r.key); //HERE
//                }
//
//                List<Event.RecDelLink> recDelLink = links.delete;
//
//                for (Event.RecDelLink r : recDelLink) {
//                    chron.correctCurrentStateField("Удалена ссылка на документ", r.key);
//                }
//            }

            chron.fixTheCurrentState(ev.getEvID());
        }
    }

    public static void fillTheTables() {

        ArrayList<String> fields;

        fillTheTableHistory();

        fields = allFields.getFields();

        if (!fields.isEmpty()) {
            for (String field : fields) {
                if (!filter.containsKey(field)) {
                    filter.put(field, false);
                }

                if (!seek.containsKey(field)) {
                    seek.put(field, false);
                }
            }
            rewriteFilterTable();
            rewriteSeekTable();
            if (chron == null) {
                fillTheObjectHistoryChronology();
            }
        }
    }

    private static void fillTheTableHistory() {
//        DefaultTableModel dtm = (DefaultTableModel) tableHistory.getModel();
        boolean eventTitleAdded;
        boolean showAll;
        ArrayList<String> filterFields = new ArrayList<>();

        showAll = checkIfFilterAll();

        if (!showAll) {
            for (Map.Entry<String, Boolean> entry : filter.entrySet()) {
                if (entry.getValue()) {
                    filterFields.add(entry.getKey());
                }
            }
        }

        window.clearHistoryVector();

        for (Event ev : eventsall) {

            eventTitleAdded = false;

//            Event ev = events.get(cal);
//                Event ev = events.get(id);

            Event.Document doc = ev.Document;

            if (doc != null) {
                List<Event.RecAddDoc> recAddDoc = doc.add;

                for (Event.RecAddDoc r : recAddDoc) {
                    if ((showAll) || fieldMustPrinted(filterFields, "Добавлено", r.key, "nemo my name", r.val)) {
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
                    if ((showAll) || fieldMustPrinted(filterFields, "Изменено", r.key, r.old, r.New)) {  //filter insert here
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
                    if ((showAll) || fieldMustPrinted(filterFields, "Удалено", r.key, r.val, "nemo my name")) {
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
                    if ((showAll) || fieldMustPrinted(filterFields, "Добавлено", "Маршрут", "nemo my name", r.text)) {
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
                    if ((showAll) || fieldMustPrinted(filterFields, "Добавлено", "Прикреплена ссылка на документ", "nemo my name", r.key)) {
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
                    if ((showAll) || fieldMustPrinted(filterFields, "Удалено", "Удалена ссылка на документ", r.key, "nemo my name")) {
                        if (!eventTitleAdded) {
                            addEventTitle(ev.getDate().getTime() + " ", ev.getAuthor());
                            eventTitleAdded = true;
                        }
                        window.addHistoryTableRow("Удалено", "Удалена ссылка на документ", r.key, "");
                        allFields.addNewField("Удалена ссылка на документ");
                    }
                }
            }
            //HERE if eventTitleAdded - add seeking fields
            if (window.getSeekCheckBox() && eventTitleAdded){
                State state = chron.findStateForId(ev.getEvID());
                HashMap<String, String> fldVals = state.getFieldsValues();
                for (Map.Entry entry: fldVals.entrySet()){
                    if (seek.containsKey(entry.getKey()) && seek.get(entry.getKey())){
                        window.addHistoryTableRow("Состояние поля", (String) entry.getKey(),"",(String) entry.getValue());
                    }
                }
            }
        }
        window.insertVectorHistoryInTable();
//        }
    }

    private static void addEventTitle(String val1, String val2) {
        val1 = val1.trim();
        val2 = val2.trim();
        window.addHistoryTableRow("", "", "", "");
        window.addHistoryTableRow(val1, val2, "", "");
    }

    private static boolean fieldMustPrinted(ArrayList<String> filterFields, String act, String key, String old, String New) {

        if (filterFields.isEmpty()) return true;

        if (!window.getFiltercheckBox()) return true;

//        if (search.isEmpty()) {
//            return filterFields.contains(key);
//        }

//        boolean sAct = act.toLowerCase().contains(search.toLowerCase());
//        boolean sKey = key.toLowerCase().contains(search.toLowerCase());
//        boolean sOld = old.toLowerCase().contains(search.toLowerCase());
//        boolean sNew = New.toLowerCase().contains(search.toLowerCase());

//        if (filterFields.isEmpty()) {
//            return sAct || sKey || sOld || sNew;
//        }

//        return filterFields.contains(key) && (sAct || sKey || sOld || sNew);
        return filterFields.contains(key);
    }

    static void addFilterTableRow(String field, boolean val) {
        window.addFilterTableRow(field, val);
    }

    static void addSeekTableRow(String field, boolean val) {
        window.addSeekTableRow(field, val);
    }

    private static boolean checkIfFilterAll() {

        if (!window.getFiltercheckBox()) return true;

        int countCheck = 0;

        for (Map.Entry<String, Boolean> entry : filter.entrySet()) {
            if (entry.getValue()) countCheck++;
        }

        return countCheck == 0 || countCheck == filter.size();
    }

    public static void rewriteFilterTable() {

        window.clearFilterVector();

        for (Map.Entry<String, Boolean> entry : filter.entrySet()) {
            addFilterTableRow(entry.getKey(), entry.getValue());
        }

        window.insertVectorFilterInTable();
    }

    public static void rewriteSeekTable() {

        window.clearSeekVector();

        for (Map.Entry<String, Boolean> entry : seek.entrySet()) {
            addSeekTableRow(entry.getKey(), entry.getValue());
        }

        window.insertVectorSeekInTable();

    }

    public static void rewriteTableHistory() {
        fillTheTableHistory();
    }

    public static void correctFilter(String key, boolean val) {
        filter.put(key, val);
    }

    public static void correctSeek(String key, boolean val) {
        seek.put(key, val);
    }

    public static void goClearFilter() {
        filter.replaceAll((k, v) -> false);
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

    static class AllFields {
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

