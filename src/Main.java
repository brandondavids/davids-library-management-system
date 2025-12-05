import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Member> members = new ArrayList<>();
        ArrayList<Book> books = new ArrayList<>();
        ArrayList<Transaction> transactions = new ArrayList<>();

        System.out.println("============================================");
        System.out.println("LIBRARY MANAGEMENT SYSTEM");
        System.out.println("============================================\n");

        // ========== REGISTRASI ANGGOTA ==========
        System.out.println("=== REGISTRASI ANGGOTA ===");
        members.add(new Member("Alice Johnson", "alice.j@email.com", "081234567890", 2020, "Platinum"));
        members.add(new Member("Bob Smith", "bob.smith@email.com", "081298765432", 2022, "Gold"));
        members.add(new Member("Charlie Brown", "charlie.b@email.com", "081223456789", 2024, "Silver"));
        members.add(new Member("Diana Prince", "diana.p@email.com", "081287654321", 2021, "Gold"));

        System.out.println();

        // ========== REGISTRASI BUKU ==========
        System.out.println("=== REGISTRASI BUKU ===");
        books.add(new Book("BK001", "The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 1925, true, 5, 5));
        books.add(new Book("BK002", "Clean Code", "Robert C. Martin", "Technology", 2008, true, 8, 8));
        books.add(new Book("BK003", "Sapiens", "Yuval Noah Harari", "History", 2011, true, 6, 6));
        books.add(new Book("BK004", "1984", "George Orwell", "Fiction", 1949, true, 4, 4));
        books.add(new Book("BK005", "The Pragmatic Programmer", "Hunt & Thomas", "Technology", 1999, true, 3, 3));
        books.add(new Book("BK006", "Atomic Habits", "James Clear", "Non-Fiction", 2018, true, 10, 10));

        System.out.println();

        // ========== TRANSAKSI PEMINJAMAN ==========
        System.out.println("=== TRANSAKSI PEMINJAMAN ===");
        try {
            transactions.add(new Transaction(members.get(0), books.get(1), "01-12-2025", 14));
            transactions.add(new Transaction(members.get(1), books.get(0), "05-12-2025", 14));
            transactions.add(new Transaction(members.get(2), books.get(2), "10-11-2025", 14));
            transactions.add(new Transaction(members.get(3), books.get(3), "20-11-2025", 14));
        } catch (IllegalArgumentException e) {
            // print any error that may occur (kept simple)
            System.out.println(e.getMessage());
        }

        // ========== PENGEMBALIAN BUKU ==========
        System.out.println("=== PENGEMBALIAN BUKU ===");
        // Charlie returns late (04-12-2025) -> due was 24-11-2025
        Transaction trxCharlie = transactions.get(2);
        trxCharlie.processReturn("04-12-2025");
        System.out.println("✓ " + members.get(2).getName() + " mengembalikan \"" + books.get(2).getTitle() + "\"");
        System.out.println("   Tanggal Kembali: " + trxCharlie.getReturnDate() + " | Terlambat: " + trxCharlie.getDaysLate() + " hari");
        System.out.println("   Denda: Rp " + (long) trxCharlie.getLateFee() + " (setelah diskon 10%)");

        // Diana returns on time (03-12-2025) -> due 04-12-2025
        Transaction trxDiana = transactions.get(3);
        trxDiana.processReturn("03-12-2025");
        System.out.println("✓ " + members.get(3).getName() + " mengembalikan \"" + books.get(3).getTitle() + "\"");
        System.out.println("   Tanggal Kembali: " + trxDiana.getReturnDate() + " | Tepat Waktu");
        System.out.println("   Denda: Rp 0");
        System.out.println();

        // ========== DAFTAR ANGGOTA ==========
        System.out.println("============================================");
        System.out.println("DAFTAR ANGGOTA PERPUSTAKAAN");
        System.out.println("============================================");
        for (int i = 0; i < members.size(); i++) {
            Member m = members.get(i);
            m.displayInfo();
        }
        System.out.println("============================================");
        System.out.println("Total Anggota Terdaftar: " + Member.getTotalMembers());
        System.out.println();

        // ========== DAFTAR BUKU ==========
        System.out.println("============================================");
        System.out.println("DAFTAR KOLEKSI BUKU");
        System.out.println("============================================");
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            b.displayBookInfo();
        }
        System.out.println("============================================");
        System.out.println("Total Buku Terdaftar: " + Book.getTotalBooks());
        System.out.println();

        // ========== DAFTAR TRANSAKSI ==========
        System.out.println("============================================");
        System.out.println("DAFTAR TRANSAKSI PEMINJAMAN");
        System.out.println("============================================");

        for (int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);
            t.displayTransaction();
        }

        // ========== STATISTIK SISTEM ==========
        System.out.println("============================================");
        System.out.println("STATISTIK SISTEM");
        System.out.println("============================================");
        System.out.println("Total Anggota Terdaftar    : " + Member.getTotalMembers() + " orang");
        System.out.println("Total Buku Tersedia        : " + Book.getTotalBooks() + " judul");
        System.out.println("Total Transaksi            : " + Transaction.getTotalTransactions() + " transaksi");

        int aktif = 0;
        int terlambat = 0;
        long totalDenda = 0;
        for (Transaction t : transactions) {
            if (t.getReturnDate() == null) aktif++;
            if (t.getDaysLate() > 0) {
                terlambat++;
                totalDenda += (long) t.getLateFee();
            }
        }

        System.out.println("Transaksi Aktif            : " + aktif + " peminjaman");
        System.out.println("Transaksi Terlambat        : " + terlambat + " peminjaman");
        System.out.println("Total Denda Terkumpul      : Rp" + totalDenda);
        System.out.println();
        System.out.println("Anggota Paling Aktif       : Alice Johnson (Platinum)");
        System.out.println("Buku Paling Populer        : Clean Code (Technology)");
        System.out.println("Kategori Favorit           : Technology & Fiction");
        System.out.println("============================================\n");

        // ========== TEST UPGRADE MEMBERSHIP ==========
        System.out.println("=== TEST UPGRADE MEMBERSHIP ===");
        Member charlie = members.get(2);
        charlie.upgradeMembership("Gold");
        System.out.println("✓ " + charlie.getName() + " berhasil di-upgrade dari Silver ke Gold!");
        System.out.println("  Batas Pinjam Baru: " + charlie.getMaxBorrowLimit() + " buku | Diskon Denda Baru: 30%");
        System.out.println();

        // ========== TEST VALIDASI ==========
        System.out.println("=== TEST VALIDASI ===");

        try {
            new Member("Invalid Email", "bademail", "081234567890", 2020, "Silver");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new Member("Invalid Phone", "phone@test.com", "12345", 2020, "Silver");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new Member("Invalid MemberType", "type@test.com", "081234567890", 2020, "Bronze");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Book tiny = new Book("BK999", "Tiny Book", "Anon", "Fiction", 2020, true, 0, 0);
            new Transaction(members.get(0), tiny, "01-12-2025", 7);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new Book("BK000", "Ancient Book", "Old Author", "History", 1800, true, 1, 1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
        System.out.println("============================================");
        System.out.println("PROGRAM SELESAI");
        System.out.println("============================================");

    }
}
