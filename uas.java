import java.util.Scanner;

public class uas {

    static Scanner input = new Scanner(System.in);

    // maksimal 2 peminjamman
    static int MAX = 2;

    // Array peminjaman
    static String[] nama = new String[MAX];
    static String[] judul = new String[MAX];
    static String[] jenisAnggota = new String[MAX];
    static int[] hari = new int[MAX];
    static double[] totalBiaya = new double[MAX];
    static String[] kategori = new String[MAX];

    static int jumlahData = 0;

    // =====menu utama=====
    static void menu() {
        System.out.println("=== sistem peminjaman buku ===");
        System.out.println("1. mencatat peminjman buku");
        System.out.println("2. menampilkan seluruh data peminjaman");
        System.out.println("3. menampilkan ringkasan pinjaman");
        System.out.println("4. keluar");
        System.out.println(" Memilih pilihan 1-4");

    }

    // Hitung biaya perhari
    static double biayaPerHari(String jenis) {
        double biaya = 0;

        switch (jenis) {
            case "Siswa":
                biaya = 1000;
                break;
            case "Mahasiswa":
                biaya = 1500;
                break;
            case "Umum":
                biaya = 2000;
                break;
        }
        return biaya;
    }

    // Menntukan Kategori
    static String tentukanKategori(double total) {
        if (total < 10000) {
            return "Hemat";
        } else if (total <= 20000) {
            return "Standar";
        } else {
            return "Premium";
        }
    }

    // ===== Tentukan Kategori =====
    static void inputData() {
        if (jumlahData >= MAX) {
            System.out.println("data peminjaman sudah penuh");
            return;
        }
        for (int i = jumlahData; i < MAX; i++) {
            System.out.println("data peminjaman ke" + (i + 1));

            System.out.println("nama peminjam:");
            nama[i] = input.next();

            System.out.println("judul buku:");
            judul[i] = input.next();

            System.out.println("Jenis Anggota(sisw/mahasiswa/umum:  ");
            jenisAnggota[i] = input.next();

            System.out.print("Jumlah Hari Peminjaman: ");
            hari[i] = input.nextInt();

            double biaya = biayaPerHari(jenisAnggota[i]);
            double total = biaya * hari[i];

            // diskon 10% jika lebih dari 7 hari
            if (hari[i] > 7) {
                total = total - (0.10 * total);
            }
            totalBiaya[i] = total;
            kategori[i] = tentukanKategori(total);

            jumlahData++;

        }
        System.out.println("data pinjaman  disimpan.");

    }

    // menu 2 tampilkan data
    static void tampilData() {
        if (jumlahData == 0) {
            System.out.println("Data peminjaman belum tersedia.");
            return;
        }

        System.out.println("\n=== DAFTAR PEMINJAMAN ===");
        for (int i = 0; i < jumlahData; i++) {
            System.out.println(
                    (i + 1) + ". " +
                            nama[i] + " | " +
                            judul[i] + " | " +
                            jenisAnggota[i] + " | " +
                            hari[i] + " hari | Rp" +
                            totalBiaya[i] + " | " +
                            kategori[i]);
        }
    }

    // ===== Menu 3: Ringkasan =====
    static void ringkasan() {
        if (jumlahData == 0) {
            System.out.println("Ringkasan belum dapat ditampilkan.");
            return;
        }

        double totalPendapatan = 0;
        int siswa = 0, mahasiswa = 0, umum = 0;

        for (int i = 0; i < jumlahData; i++) {
            totalPendapatan += totalBiaya[i];

            switch (jenisAnggota[i]) {
                case "Siswa":
                    siswa++;
                    break;
                case "Mahasiswa":
                    mahasiswa++;
                    break;
                case "Umum":
                    umum++;
                    break;
            }
        }
        System.out.println("ringkasan apa yg dipinjam");
        System.out.println("Total Pendapatan : Rp" + totalPendapatan);
        System.out.println("Jumlah Siswa : " + siswa);
        System.out.println("Jumlah Mahasiswa : " + mahasiswa);
        System.out.println("Jumlah Umum : " + umum);
    }

    // progres utama
    public static void main(String[] args) {
        int pilih;

        do { 
            menu();
            pilih = input.nextInt();

            switch (pilih) {
                case 1:
                    inputData();
                    break;
                case 2:
                    tampilData();
                    break;
                case 3:
                    ringkasan();
                    break;
                case 4:
                    System.out.println("SAMPAI JUMPA DI LAIN HARI");
            }   
       
       
    
        }   
        
    } 
    
    


    

        
    
        
        
    

