import java.util.*;

class Pemain {
    int tinggi;
    int berat;

    Pemain(int tinggi, int berat) {
        this.tinggi = tinggi;
        this.berat = berat;
    }

    public String toString() {
        return "Tinggi: " + tinggi + " cm, Berat: " + berat + " kg";
    }
}

public class Nomor1 {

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

        // a. Tinggi badan ascending
        System.out.println("=== Tinggi Ascending ===");
        timA.sort(Comparator.comparingInt(p -> p.tinggi));
        tampilkan(timA);

        // Tinggi descending
        System.out.println("\n=== Tinggi Descending ===");
        timA.sort((p1, p2) -> p2.tinggi - p1.tinggi);
        tampilkan(timA);

        // b. Berat ascending
        System.out.println("\n=== Berat Ascending ===");
        timA.sort(Comparator.comparingInt(p -> p.berat));
        tampilkan(timA);

        // Berat descending
        System.out.println("\n=== Berat Descending ===");
        timA.sort((p1, p2) -> p2.berat - p1.berat);
        tampilkan(timA);

        // c. Min Max Tim A
        System.out.println("\n=== Min Max Tim A ===");
        minMax(timA);

        // Min Max Tim B
        System.out.println("\n=== Min Max Tim B ===");
        minMax(timB);

        // d. Copy Tim B ke Tim C
        ArrayList<Pemain> timC = new ArrayList<>(timB);

        System.out.println("\n=== Tim C ===");
        tampilkan(timC);
    }

    static void tampilkan(ArrayList<Pemain> tim) {
        for (Pemain p : tim) {
            System.out.println(p);
        }
    }

    static void minMax(ArrayList<Pemain> tim) {

        int minTinggi = tim.get(0).tinggi;
        int maxTinggi = tim.get(0).tinggi;

        int minBerat = tim.get(0).berat;
        int maxBerat = tim.get(0).berat;

        for (Pemain p : tim) {

            if (p.tinggi < minTinggi)
                minTinggi = p.tinggi;

            if (p.tinggi > maxTinggi)
                maxTinggi = p.tinggi;

            if (p.berat < minBerat)
                minBerat = p.berat;

            if (p.berat > maxBerat)
                maxBerat = p.berat;
        }

        System.out.println("Tinggi minimum : " + minTinggi);
        System.out.println("Tinggi maksimum : " + maxTinggi);

        System.out.println("Berat minimum : " + minBerat);
        System.out.println("Berat maksimum : " + maxBerat);
    }
}