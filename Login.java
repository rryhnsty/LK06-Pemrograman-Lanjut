package lk06;

import java.util.*;

public class Login {
    public static boolean login() {
        Scanner in = new Scanner(System.in);
        System.out.print("NIP: ");
        String nip = in.nextLine();

        System.out.print("Nama: ");
        String nama = in.nextLine();

        List<String> data = FileHelper.baca("pegawai.txt");

         if (data.isEmpty()) {
            System.out.println("Data pegawai kosong!");
            return false;
        }
        
        for (String d : data) {
            String[] p = d.split(",");

            if (p.length < 2) 
                continue;

            if (p[0].equals(nip) && p[1].equals(nama)) {
                return true;
            }
        }
        return false;
    }
}