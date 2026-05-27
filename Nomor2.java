import java.util.*;

class Pemain {
    int tinggi;
    int berat;

    Pemain(int tinggi, int berat) {
        this.tinggi = tinggi;
        this.berat = berat;
    }
}

public class Nomor2 {

    public static void main(String[] args) {

        ArrayList<Pemain> timA = new ArrayList<>();
        ArrayList<Pemain> timB = new ArrayList<>();

        // Data Tim A
        timA.add(new Pemain(168, 50));
        timA.add(new Pemain(170, 60));
        timA.add(new Pemain(165, 56));
        timA.add(new Pemain(168, 55));
        timA.add(new Pemain(172, 60));
        timA.add(new Pemain(170, 70));
        timA.add(new Pemain(169, 66));
        timA.add(new Pemain(165, 56));
        timA.add(new Pemain(171, 72));
        timA.add(new Pemain(166, 56));

        // Data Tim B
        timB.add(new Pemain(170, 66));
        timB.add(new Pemain(167, 60));
        timB.add(new Pemain(165, 59));
        timB.add(new Pemain(166, 58));
        timB.add(new Pemain(168, 58));
        timB.add(new Pemain(175, 71));
        timB.add(new Pemain(172, 68));
        timB.add(new Pemain(171, 68));
        timB.add(new Pemain(168, 65));
        timB.add(new Pemain(169, 60));

        // Ambil tinggi Tim B
        ArrayList<Integer> tinggiTimB = new ArrayList<>();

        for (Pemain p : timB) {
            tinggiTimB.add(p.tinggi);
        }

        Collections.sort(tinggiTimB);

        // Ambil berat Tim A
        ArrayList<Integer> beratTimA = new ArrayList<>();

        for (Pemain p : timA) {
            beratTimA.add(p.berat);
        }

        Collections.sort(beratTimA);

        // b. Tinggi 168 dan 160 Tim B
        System.out.println("Jumlah tinggi 168 Tim B : "
                + hitung(tinggiTimB, 168));

        System.out.println("Jumlah tinggi 160 Tim B : "
                + hitung(tinggiTimB, 160));

        // c. Berat 56 dan 53 Tim A
        System.out.println("Jumlah berat 56 Tim A : "
                + hitung(beratTimA, 56));

        System.out.println("Jumlah berat 53 Tim A : "
                + hitung(beratTimA, 53));

        // d. Cek data sama
        System.out.println("\n=== Data Sama ===");

        boolean ada = false;

        for (Pemain a : timA) {

            for (Pemain b : timB) {

                if (a.tinggi == b.tinggi ||
                        a.berat == b.berat) {

                    System.out.println(
                            "Ada data sama");
                    ada = true;
                    break;
                }
            }
        }

        if (!ada) {
            System.out.println("Tidak ada data sama");
        }
    }

    static int hitung(ArrayList<Integer> data,
            int target) {

        int index =
                Collections.binarySearch(data,
                        target);

        if (index < 0) {
            return 0;
        }

        int jumlah = 1;

        int kiri = index - 1;

        while (kiri >= 0 &&
                data.get(kiri) == target) {

            jumlah++;
            kiri--;
        }

        int kanan = index + 1;

        while (kanan < data.size() &&
                data.get(kanan) == target) {

            jumlah++;
            kanan++;
        }

        return jumlah;
    }
}