package latihanalgodat;

// LinkedList.java
// Implementasi Single Linked List dengan data lengkap ikan

public class LinkedList {
    private Node head;

    public LinkedList() {
        head = null;
    }

    // Tambah node di depan
    public void addFirst(String namaIkan, String kelangkaan, String lokasi, double ukuran) {
        Node node = new Node(namaIkan, kelangkaan, lokasi, ukuran);
        node.next = head;
        head = node;
    }

    // Tambah node di akhir
    public void addLast(String namaIkan, String kelangkaan, String lokasi, double ukuran) {
        Node node = new Node(namaIkan, kelangkaan, lokasi, ukuran);
        if (head == null) {
            head = node;
            return;
        }
        Node cur = head;
        while (cur.next != null)
            cur = cur.next;
        cur.next = node;
    }

    // Hapus node pertama
    public void deleteFirst() {
        if (head == null)
            return;
        head = head.next;
    }

    // Hapus node terakhir
    public void deleteLast() {
        if (head == null)
            return;
        if (head.next == null) {
            head = null;
            return;
        }
        Node cur = head;
        while (cur.next.next != null)
            cur = cur.next;
        cur.next = null;
    }

    // Tampilkan isi jalinan
    public String toString() {
        if (head == null)
            return "(kosong)";
        StringBuilder sb = new StringBuilder();
        Node cur = head;
        while (cur != null) {
            sb.append(cur.namaIkan);
            if (cur.next != null)
                sb.append(" -> ");
            cur = cur.next;
        }
        return sb.toString();
    }

    public Node getHead() {
        return head;
    }
}
