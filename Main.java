package latihanalgodat;

// Main.java
// Simulasi 10 langkah cerita "Jalinan Takdir" menggunakan linked list berisi data ikan

public class Main {
    public static void main(String[] args) {
        LinkedList jalinan = new LinkedList();

        System.out.println("=== Simulasi Jalinan Takdir ===\n");

        // Langkah 1
        jalinan.addLast("Conspi Angelfish", "Common", "Ocean", 3.53);
        System.out.println("Langkah 1: Tambah akhir -> Conspi Angelfish");
        System.out.println("Jalinan: " + jalinan + "\n");

        // Langkah 2
        jalinan.addLast("Pufferfish", "Epic", "Tropical Grove", 0.74);
        System.out.println("Langkah 2: Tambah akhir -> Pufferfish");
        System.out.println("Jalinan: " + jalinan + "\n");

        // Langkah 3
        jalinan.addLast("Lionfish", "Uncommon", "Coral Reefs", 7.1);
        System.out.println("Langkah 3: Tambah akhir -> Lionfish");
        System.out.println("Jalinan: " + jalinan + "\n");

        // Langkah 4
        jalinan.deleteLast();
        System.out.println("Langkah 4: Hapus akhir (Gema memudar)");
        System.out.println("Jalinan: " + jalinan + "\n");

        // Langkah 5
        jalinan.addFirst("Dark Tentacle", "Rare", "Esoteric Depths", 1.32);
        System.out.println("Langkah 5: Tambah depan -> Dark Tentacle");
        System.out.println("Jalinan: " + jalinan + "\n");

        // Langkah 6
        jalinan.addFirst("Kraken", "Secret", "Lost Isle", 389.73);
        System.out.println("Langkah 6: Tambah depan -> Kraken");
        System.out.println("Jalinan: " + jalinan + "\n");

        // Langkah 7
        jalinan.addFirst("Magma Shark", "Mythic", "Kohana Volcano", 8.59);
        System.out.println("Langkah 7: Tambah depan -> Magma Shark");
        System.out.println("Jalinan: " + jalinan + "\n");

        // Langkah 8
        jalinan.addLast("Lake Sturgeon", "Legendary", "Fisherman Island", 477.9);
        System.out.println("Langkah 8: Tambah akhir -> Lake Sturgeon");
        System.out.println("Jalinan: " + jalinan + "\n");

        // Langkah 9
        jalinan.deleteLast();
        System.out.println("Langkah 9: Hapus akhir (Gema Agung memudar)");
        System.out.println("Jalinan: " + jalinan + "\n");

        // Langkah 10
        jalinan.deleteFirst();
        System.out.println("Langkah 10: Hapus depan (lepaskan Sang Kunci)");
        System.out.println("Jalinan: " + jalinan + "\n");

        // Menampilkan hasil akhir
        System.out.println("=== Detail Ikan yang Tersisa ===");
        Node cur = jalinan.getHead();
        if (cur == null) {
            System.out.println("(Jalinan kosong)");
        } else {
            int i = 1;
            while (cur != null) {
                System.out.println(i + ". Nama Ikan : " + cur.namaIkan);
                System.out.println("   Kelangkaan: " + cur.kelangkaan);
                System.out.println("   Lokasi    : " + cur.lokasi);
                System.out.println("   Ukuran    : " + cur.ukuran + " kg\n");
                cur = cur.next;
                i++;
            }
        }
    }
}

