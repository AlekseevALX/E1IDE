package com.e1ide;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class FileReader {
    public static List<String> readAllLines(String file){
        List<String> listStr;
        try {
            listStr = Files.readAllLines(Paths.get(file));
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

        if (listStr.isEmpty()) {
            System.out.println("listStr is empty!");
            return null;
        }
        else
            return listStr;
    }
}
