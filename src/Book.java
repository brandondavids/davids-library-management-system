import java.time.LocalDate;

class Book {
    private String bookId;
    private String title;
    private String author;
    private String category;
    private int publicationYear;
    private boolean isAvailable;
    private int totalCopies;
    private int availableCopies;
    private static int totalBooks = 0;

    public Book() {
        totalBooks++;
        this.bookId = String.format("BK%03d", totalBooks);
        this.title = "Unknown";
        this.author = "Unknown";
        this.category = "Unknown";
        this.publicationYear = LocalDate.now().getYear();
        this.isAvailable = true;
        this.totalCopies = 1;
        this.availableCopies = 1;

        System.out.println("✓ Buku berhasil ditambahkan: " + bookId + " - \"" + title + "\" by " + author);
    }

    public Book(String bookId, String title, String author, String category, int publicationYear, boolean isAvailable, int totalCopies, int availableCopies) {
        validateTitleAuthor(title, author);
        validateCategory(category);
        validatePublicationYear(publicationYear);
        validateCopies(totalCopies, totalCopies);

        totalBooks++;
        this.bookId = String.format("BK%03d", totalBooks);
        this.title = title;
        this.author = author;
        this.category = category;
        this.publicationYear = publicationYear;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.isAvailable = (availableCopies > 0);

        System.out.println("✓ Buku berhasil ditambahkan: " + bookId + " - \"" + title + "\" by " + author);
    }

    public void displayBookInfo() {
        System.out.println("[" + bookId + "] " + title);
        System.out.println("Penulis         : " + author);
        System.out.println("Kategori        : " + category);
        System.out.println("Tahun Terbit    : " + publicationYear);
        System.out.println("Umur Buku       : " + getBookAge() + " tahun");
        System.out.println("Total Copy      : " + getTotalCopies() + " eksemplar");
        System.out.println("Tersedia        :" + getAvailableCopies() + " eksemplar | Status: " + getAvailabilityStatus());
        System.out.println("-----------------------------------------------------");
    }

    private void validateTitleAuthor(String title, String author) {
        if (title == null || title.isEmpty()) throw new IllegalArgumentException("✗ Error: Title tidak boleh kosong!");
        if (author == null || author.isEmpty()) throw new IllegalArgumentException("✗ Error: Author tidak boleh kosong!");
    }
    private void validateCategory(String category) {
        if (!(category.equals("Fiction") || category.equals("Non-Fiction") || category.equals("Science") || category.equals("Technology") || category.equals("History")))
            throw new IllegalArgumentException("✗ Error: Category harus salah satu dari: Fiction/Non-Fiction/Science/Technology/History!");
    }
    private void validatePublicationYear(int y) {
        if (y < 1900 || y > 2025) throw new IllegalArgumentException("✗ Error: Tahun terbit harus antara 1900 - 2025!");
    }
    private void validateCopies(int total, int avail) {
        if (total < 0) throw new IllegalArgumentException("✗ Error: Total copies harus >= 0!");
        if (avail < 0) throw new IllegalArgumentException("✗ Error: Available copies harus >= 0!");
        if (avail > total) throw new IllegalArgumentException("✗ Error: Available copies tidak boleh lebih dari total copies!");
    }

    public boolean borrowBook() {
        if (availableCopies > 0) {
            availableCopies--;
            isAvailable = availableCopies > 0;
            return true;
        } else {
            isAvailable = false;
            return false;
        }
    }

    public void returnBook() {
        if (availableCopies < totalCopies) {
            availableCopies++;
            isAvailable = availableCopies > 0;
        }
    }

    public int getBookAge() {
        return LocalDate.now().getYear() - publicationYear;
    }

    public boolean isNewRelease() {
        return (LocalDate.now().getYear() - publicationYear) <= 2;
    }

    public String getAvailabilityStatus() {
        if (availableCopies == 0) return "Tidak Tersedia ✗";
        if (availableCopies > 5) return "Banyak Tersedia ✓";
        return "Terbatas ⚠️";
    }

    public static int getTotalBooks() { return totalBooks; }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getPublicationYear() { return publicationYear; }
    public boolean getIsAvailable() { return isAvailable; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    public void setTitle(String title) { if (title != null || !title.isEmpty()) this.title = title; }
    public void setAuthor(String author) { if (author != null || !author.isEmpty()) this.author = author; }
    public void setCategory(String category) { validateCategory(this.category); this.category = category; }
    public void setPublicationYear(int y) { validatePublicationYear(y); this.publicationYear = y; }
    public void setIsAvailable(boolean avail) { this.isAvailable = avail; }
    public void setTotalCopies(int totalCopies) { validateCopies(totalCopies, this.availableCopies); this.totalCopies = totalCopies; }
    public void setAvailableCopies(int availableCopies) { validateCopies(this.totalCopies, availableCopies); this.availableCopies = availableCopies; this.isAvailable = availableCopies > 0; }
}
