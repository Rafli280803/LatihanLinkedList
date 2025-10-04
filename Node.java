package latihanalgodat;

public class Node {
    String namaIkan;
    String kelangkaan;
    String lokasi;
    double ukuran;
    Node next;

    public Node(String namaIkan, String kelangkaan, String lokasi, double ukuran) {
        this.namaIkan = namaIkan;
        this.kelangkaan = kelangkaan;
        this.lokasi = lokasi;
        this.ukuran = ukuran;
        this.next = null;
    }
}
