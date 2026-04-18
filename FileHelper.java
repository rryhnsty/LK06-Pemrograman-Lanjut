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

    public static void update(String file, int index, String dataBaru) {
        try {
            List<String> list = baca(file);

            if (index < 0 || index >= list.size()) {
                System.out.println("Index tidak ditemukan!");
                return;
            }

            list.set(index, dataBaru); 

            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            for (String s : list) {
                bw.write(s);
                bw.newLine();
            }
            bw.close();

            System.out.println("Data berhasil diupdate!");

        } catch (IOException e) {
            System.out.println("Error update file: " + e.getMessage());
        }
    }

    public static void hapus(String file, int index) {
        try {
            List<String> list = baca(file);

            if (index < 0 || index >= list.size()) {
                System.out.println("Index tidak ditemukan!");
                return;
            }

            list.remove(index);

            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            for (String s : list) {
                bw.write(s);
                bw.newLine();
            }
            bw.close();

            System.out.println("Data berhasil dihapus!");

        } catch (IOException e) {
            System.out.println("Error hapus file: " + e.getMessage());
        }
    }

    public static int hitung(String file, String keyword, int posisi) {
        int count = 0;
        List<String> data = baca(file);

        for (String d : data) {
            String[] p = d.split(",");

            if (p[posisi].equals(keyword)) {
                count++;
            }
        }
        return count;
    }
}