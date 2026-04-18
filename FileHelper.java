package lk06;

import java.io.*;
import java.util.*;

public class FileHelper {
    public static void tulis(String file, String data) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(file, true));
            bw.write(data);
            bw.newLine();
            bw.close();
        } catch (IOException e) {
            System.out.println("Error tulis file: " + e.getMessage());
        }
}

    public static List<String> baca(String file) {
        List<String> list = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                list.add(line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error baca file: " + e.getMessage());
        }
        return list;
    }
}