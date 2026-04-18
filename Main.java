package lk06;
import java.util.*;

public class Main {
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            if (Login.login()) {
                System.out.println("\nLogin berhasil!");
                break;
            } else {
                System.out.println("Login gagal, coba lagi!\n");
            }
        }

        int pilih;
        do {
            judul("SISTEM PERPUSTAKAAN SMP");

            System.out.println("1. Input Data Siswa");
            System.out.println("2. Lihat Data Siswa");
            System.out.println("3. Edit Data Siswa");
            System.out.println("4. Hapus Data Siswa");
            System.out.println("5. Pinjam Buku");
            System.out.println("6. Laporan");
            System.out.println("0. Keluar");

            garis();
            System.out.print("Pilih menu: ");
            pilih = Integer.parseInt(in.nextLine());

            switch (pilih) {
                case 1: inputSiswa(); break;
                case 2: lihatSiswa(); break;
                case 3: editSiswa(); break;
                case 4: hapusSiswa(); break;
                case 5: pinjam(); break;
                case 6: laporan(); break;
                case 0: System.out.println("Terima kasih!"); break;
                default: System.out.println("Menu tidak valid!");
            }

        } while (pilih != 0);
    }

    static void garis() {
        System.out.println("========================================");
    }

    static void judul(String text) {
        garis();
        System.out.println("        " + text);
        garis();
    }

    static void inputSiswa() {
        judul("INPUT DATA SISWA");

        System.out.print("NIS     : ");
        String nis = in.nextLine();

        System.out.print("Nama    : ");
        String nama = in.nextLine();

        System.out.print("Alamat  : ");
        String alamat = in.nextLine();

        Siswa s = new Siswa(nis, nama, alamat);
        FileHelper.tulis("siswa.txt", s.toString());

        System.out.println("\nData berhasil disimpan!");
    }

    static void lihatSiswa() {
        judul("DATA SISWA");

        System.out.printf("%-10s %-15s %-15s\n", "NIS", "NAMA", "ALAMAT");
        garis();

        List<String> data = FileHelper.baca("siswa.txt");

        for (String d : data) {
            String[] p = d.split(",");

            if (p.length < 3) continue; 

            System.out.printf("%-10s %-15s %-15s\n", p[0], p[1], p[2]);
        }
    }

    static void editSiswa() {
        judul("EDIT DATA SISWA");

        List<String> data = FileHelper.baca("siswa.txt");

        if (data.isEmpty()) {
            System.out.println("Data kosong!");
            return;
        }

        for (int i = 0; i < data.size(); i++) {
            System.out.println(i + ". " + data.get(i));
        }

        System.out.print("Pilih index: ");
        int index = Integer.parseInt(in.nextLine());

        System.out.print("Nama baru   : ");
        String nama = in.nextLine();

        System.out.print("Alamat baru : ");
        String alamat = in.nextLine();

        String[] p = data.get(index).split(",");
        if (p.length < 3) return;

        String dataBaru = p[0] + "," + nama + "," + alamat;

        FileHelper.update("siswa.txt", index, dataBaru);
    }
    
    static void hapusSiswa() {
        judul("HAPUS DATA SISWA");

        List<String> data = FileHelper.baca("siswa.txt");

        if (data.isEmpty()) {
            System.out.println("Data kosong!");
            return;
        }

        for (int i = 0; i < data.size(); i++) {
            System.out.println(i + ". " + data.get(i));
        }

        System.out.print("Pilih index: ");
        int index = Integer.parseInt(in.nextLine());

        FileHelper.hapus("siswa.txt", index);
    }

    static void pinjam() {
        judul("TRANSAKSI PINJAM");

        System.out.print("Kode Transaksi : ");
        String kode = in.nextLine();

        System.out.print("NIS            : ");
        String nis = in.nextLine();

        System.out.print("Kode Buku      : ");
        String buku = in.nextLine();

        String data = kode + "," + nis + "," + buku + ",2026-04-17,0";
        FileHelper.tulis("transaksi.txt", data);

        System.out.println("\nBuku berhasil dipinjam!");
    }

    static void laporan() {
        judul("LAPORAN BUKU BELUM KEMBALI");

        List<String> data = FileHelper.baca("transaksi.txt");

        for (String d : data) {
            String[] p = d.split(",");
            
            if (p.length < 5) continue;

            if (p[4].equals("0")) {
                System.out.println("NIS: " + p[1] +
                                   " | Buku: " + p[2] +
                                   " | Tgl: " + p[3]);
            }
        }
    }
}