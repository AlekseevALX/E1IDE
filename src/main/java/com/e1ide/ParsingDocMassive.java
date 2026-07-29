package com.e1ide;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParsingDocMassive {

    static HashMap<String, QlikRow> docs = new HashMap<>();

    static void startSearching(ArrayList<Event> eventsall) {
        QlikRow qlikRow;
        for (Event event:eventsall){
            qlikRow = docs.get(event.getDocID());

            if (qlikRow == null){
                qlikRow = new QlikRow();
                qlikRow.setDocID(event.getDocID());
                qlikRow.addEvent(event);
                docs.put(qlikRow.getDocID(), qlikRow);
            }
            else {
                qlikRow.addEvent(event);
            }
        }

        for (Map.Entry<String, QlikRow> entry: docs.entrySet() ){
            QlikRow qDoc = entry.getValue();
            ArrayList<Event> events = qDoc.getEvents();
            for (Event event: events){
                Event.Document d = event.getDocument();
                if (d != null){
                    for (Event.RecAddDoc rdoc: d.getAdd()){
                        if (rdoc != null && rdoc.key.equals("Документ/Поставщик/Поставщик Наименование")){
                            qDoc.setCounteragent(rdoc.val);
                        }
                    }
                }

            }
        }

        Result result = new Result();
        HashMap<String, String> statuses = new HashMap<>();

        for (Map.Entry<String, QlikRow> entry: docs.entrySet() ){
            QlikRow qDoc = entry.getValue();
            ArrayList<Event> events = qDoc.getEvents();
            for (Event event: events){
                Event.Document dd = event.getDocument();
                if (dd != null){
                    for (Event.RecChangeDoc rchdoc: dd.change){
                        if (rchdoc != null && rchdoc.key.equals("Документ/Статус") && rchdoc.New.equals("Новая") && rchdoc.old.equals("Закрыта") && event.author.contains("Иванов Иван Иванович")){
                            result.addDoc(qDoc.getCounteragent(), qDoc.getDocID());
                            statuses.put(qDoc.getCounteragent(), "Закрыта - Новая");
                        }
                    }
                }

            }
        }

        for (Map.Entry<String, QlikRow> entry: docs.entrySet() ){
            QlikRow qDoc = entry.getValue();
            ArrayList<Event> events = qDoc.getEvents();
            for (Event event: events){
                Event.Document dd = event.getDocument();
                if (dd != null){
                    for (Event.RecChangeDoc rchdoc: dd.change){
                        if (rchdoc != null && rchdoc.key.equals("Документ/Статус") && rchdoc.New.equals("Новая") && rchdoc.old.equals("Приостановлена") && event.author.contains("Иванов Иван Иванович")){
                            result.addDoc(qDoc.getCounteragent(), qDoc.getDocID());
                            statuses.put(qDoc.getCounteragent(), "Приостановлена - Новая");
                        }
                    }
                }

            }
        }

        HashMap<String, ArrayList<String>> docs = result.getDocs();

        for (Map.Entry<String, ArrayList<String>> entry:docs.entrySet()){
            System.out.print(statuses.get(entry.getKey()) + ", ");
            System.out.print(entry.getKey() + ", ");
            ArrayList<String> arrayList = entry.getValue();
            for (String s: arrayList){
                System.out.print(s + ",");
            }
            System.out.println();
        }

        int a = 3;//D-D
    }

}
