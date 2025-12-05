import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

class Transaction {
    private String transactionId;
    private Member member;
    private Book book;
    private String borrowDate; // format dd-MM-yyyy
    private String dueDate;
    private String returnDate; // null jika belum
    private int daysLate;
    private double lateFee;
    private static int totalTransactions = 0;
    public static final double LATE_FEE_PER_DAY = 2000.0;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Transaction(Member member, Book book, String borrowDate, int borrowDurationDays) {
        if (member == null || book == null) throw new IllegalArgumentException("✗ Error: Member/book tidak boleh null");
        LocalDate b = parse(borrowDate);
        if (borrowDurationDays <= 0) throw new IllegalArgumentException("✗ Error: borrowDurationDays harus > 0");

        boolean ok = book.borrowBook();
        if (!ok) throw new IllegalArgumentException("✗ Error: Buku tidak tersedia untuk dipinjam");

        totalTransactions++;
        this.transactionId = String.format("TRX%03d", totalTransactions);
        this.member = member;
        this.book = book;
        this.borrowDate = b.format(FMT);
        LocalDate due = b.plusDays(borrowDurationDays);
        this.dueDate = due.format(FMT);
        this.returnDate = null;
        this.daysLate = 0;
        this.lateFee = 0.0;

        System.out.println("✓ Peminjaman berhasil: " + member.getName() + " meminjam \"" + book.getTitle() + "\"");
        System.out.println("   Tanggal Pinjam: " + this.borrowDate + " | Jatuh Tempo: " + this.dueDate);
    }

    private LocalDate parse(String d) {
        try {
            return LocalDate.parse(d, FMT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("✗ Error: Format tanggal harus DD-MM-YYYY");
        }
    }

    public void processReturn(String returnDate) {
        LocalDate r = parse(returnDate);
        LocalDate b = parse(this.borrowDate);
        if (r.isBefore(b)) throw new IllegalArgumentException("✗ Error: returnDate tidak boleh sebelum borrowDate");
        this.returnDate = r.format(FMT);
        LocalDate due = parse(this.dueDate);
        if (r.isAfter(due)) {
            this.daysLate = (int) (r.toEpochDay() - due.toEpochDay());
        } else {
            this.daysLate = 0;
        }
        calculateLateFee();
        this.book.returnBook();
    }

    public void calculateLateFee() {
        double discount = member.getMembershipDiscount();
        this.lateFee = daysLate * LATE_FEE_PER_DAY * (1 - discount);
    }

    public void displayTransaction() {
        System.out.println("[" + getTransactionId() + "] " + getTransactionStatus());
        System.out.println("Peminjam      : " + member.getName() + " (" + member.getMemberId() + ") - " + member.getMembershipType());
        System.out.println("Buku          : " + book.getTitle() + " (" + book.getBookId() + ")");
        System.out.println("Tgl Pinjam    : " + getBorrowDate());
        System.out.println("Tgl Tempo     : " + getDueDate());

        if (getReturnDate() == null) {
            if (isOverdue(LocalDate.now().format(FMT))) {
                LocalDate due = LocalDate.parse(getDueDate(), FMT);
                LocalDate today = LocalDate.now();
                long lateDays = today.toEpochDay() - due.toEpochDay();

                System.out.println("Status        : Terlambat (" + lateDays + " hari)");
            } else {
                // Hitung sisa hari sampai jatuh tempo
                LocalDate today = LocalDate.now();
                LocalDate due = LocalDate.parse(getDueDate(), FMT);
                long daysRemaining = due.toEpochDay() - today.toEpochDay();

                if (daysRemaining == 0)
                    System.out.println("Status        : Masih Dipinjam (Jatuh tempo hari ini)");
                else
                    System.out.println("Status        : Masih Dipinjam (" + daysRemaining + " hari lagi)");
            }
        } else {
            System.out.println("Tgl Kembali   : " + getReturnDate());
            System.out.println("Terlambat     : " + getDaysLate() + " hari");
            System.out.println("Denda         : Rp" + (long) getLateFee());
        }

        System.out.println("--------------------------------------------");
    }

    public boolean isOverdue(String currentDate) {
        if (this.returnDate != null) return false;
        LocalDate cur = parse(currentDate);
        LocalDate due = parse(this.dueDate);
        return cur.isAfter(due);
    }

    public String getTransactionStatus() {
        if (returnDate != null) {
            if (daysLate > 0) return "Selesai - Terlambat";
            return "Selesai - Tepat Waktu";
        } else {
            LocalDate today = LocalDate.now();
            LocalDate due = parse(this.dueDate);
            if (today.isAfter(due)) return "Terlambat";
            return "Aktif";
        }
    }

    public String getTransactionId() { return transactionId; }
    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public String getBorrowDate() { return borrowDate; }
    public String getDueDate() { return dueDate; }
    public String getReturnDate() { return returnDate; }
    public int getDaysLate() { return daysLate; }
    public double getLateFee() { return lateFee; }
    public static int getTotalTransactions() { return totalTransactions; }
}