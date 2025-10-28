package com.elevator.util;

import java.util.*;
import java.io.*;

/**
 * Handles saving and loading elevator movement logs.
 */
public class LogFileUtil {

    /** Saves the log map to a text file */
    public static void saveLogs(Map<Integer, List<String>> logs, String filename) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Map.Entry<Integer, List<String>> entry : logs.entrySet()) {
                bw.write("Elevator:" + entry.getKey());
                bw.newLine();
                for (String s : entry.getValue()) {
                    bw.write(s);
                    bw.newLine();
                }
                bw.write("END");
                bw.newLine();
            }
        }
    }

    /** Reads log data from a text file */
    public static Map<Integer, List<String>> loadLogs(String filename) throws IOException {
        Map<Integer, List<String>> logs = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            Integer curId = null;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("Elevator:")) {
                    curId = Integer.parseInt(line.split(":")[1]);
                    logs.put(curId, new ArrayList<>());
                } else if ("END".equals(line)) {
                    curId = null;
                } else if (curId != null) {
                    logs.get(curId).add(line);
                }
            }
        }
        return logs;
    }
}
