package com.e1ide;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Flows {

    public static HashMap<String, Flow> flows = new HashMap<>();

    public static void addFlow(String flow) {
        if (flows.isEmpty()) {
            flows.put(flow, new Flow(flow));
            return;
        }

        Flow oldFlow = flows.get(flow);

        if (oldFlow == null) {
            flows.put(flow, new Flow(flow));
        }

    }

    public static HashMap<String, Flow> getFlows() {
        return flows;
    }

    public static void findFlows() throws IOException {
        HashMap<String, String> sett = MainClass.getUserSettingsMap();
        String path = sett.get("configPath").concat("\\Толстый\\FLOWS");
        List<Path> list = Files.list(Paths.get(path)).toList();
        for (Path p:list) {
            System.out.println(p.getFileName());
            addFlow(p.getFileName().toString());
            short s = 1;
        }
    }
}
