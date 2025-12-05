import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

class Member {
    private String memberId;
    private String name;
    private String email;
    private String phoneNumber;
    private int registrationYear;
    private String membershipType;
    private static int totalMembers = 0;

    public Member() {
        totalMembers++;
        this.memberId = String.format("M%03d", totalMembers);
        this.name = "Unknown";
        this.email = "unknown@domain.com";
        this.phoneNumber = "0000000000";
        this.registrationYear = LocalDate.now().getYear();
        this.membershipType = "Silver ⭐";

        System.out.println("✓ Anggota berhasil ditambahkan: " + memberId + " - " + name + " (" + membershipType + ")");
    }

    public Member(String name, String email, String phoneNumber, int registrationYear, String membershipType) {
        validateName(name);
        validateEmail(email);
        validatePhone(phoneNumber);
        validateRegistrationYear(registrationYear);
        validateMembershipType(membershipType);

        totalMembers++;
        this.memberId = String.format("M%03d", totalMembers);
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.registrationYear = registrationYear;
        this.membershipType = membershipType;

        System.out.println("✓ Anggota berhasil ditambahkan: " + memberId + " - " + name + " (" + membershipType + ")");
    }

    private void validateName(String name) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("✗ Error: Name tidak boleh kosong");
    }
    private void validateEmail(String email) {
        if (email == null || !email.contains("@") || !email.contains(".")) throw new IllegalArgumentException("✗ Error: Email tidak valid (harus mengandung @ dan .)");
    }
    private void validatePhone(String phone) {
        if (phone == null) throw new IllegalArgumentException("Phone number tidak boleh kosong!");
        if (phone.length() < 10 || phone.length() > 13) throw new IllegalArgumentException("✗ Error: Nomor telepon harus 10-13 digit");
    }
    private void validateRegistrationYear(int y) {
        if (y < 2015 || y > 2025) throw new IllegalArgumentException("✗ Error: Tahun registrasi tidak valid (2015 - 2025)");
    }
    private void validateMembershipType(String t) {
        if (!(t.equals("Silver") || t.equals("Gold") || t.equals("Platinum")))
            throw new IllegalArgumentException("✗ Error: Membership type harus Silver/Gold/Platinum");
    }

    public void displayInfo() {
        System.out.println("[" + memberId + "] " + name);
        System.out.println("Email           : " + email);
        System.out.println("Phone           : " + phoneNumber);
        System.out.println("Membership      : " + membershipType + getStars());
        System.out.println("Tahun Daftar    : " + registrationYear);
        System.out.println("Durasi Member   : " + getMembershipDuration() + " tahun");
        System.out.println("Batas Pinjam    :" + getMaxBorrowLimit() + " buku");
        System.out.println("Diskon Denda    :" + getMembershipDiscount() * 100 + "%");
        System.out.println("-----------------------------------------------------");
    }

    public void upgradeMembership(String newType) {
        if (newType == null) throw new IllegalArgumentException("Upgrade tidak boleh kosong!");
        if (!(newType.equals("Silver") || newType.equals("Gold") || newType.equals("Platinum")))
            throw new IllegalArgumentException("✗ Error: Upgrade harus salah satu dari: Silver/Gold/Platinum!");

        List<String> order = Arrays.asList("Silver", "Gold", "Platinum");
        int cur = order.indexOf(this.membershipType);
        int nxt = order.indexOf(newType);
        if (nxt > cur) this.membershipType = newType;
    }

    public int getMaxBorrowLimit() {
        switch (membershipType) {
            case "Gold": return 7;
            case "Platinum": return 10;
            default: return 5;
        }
    }
    public int getMembershipDuration() {
        return LocalDate.now().getYear() - registrationYear;
    }

    public double getMembershipDiscount() {
        switch (membershipType) {
            case "Gold": return 0.3;
            case "Platinum": return 0.5;
            default: return 0.1;
        }
    }

    public String getStars() {
        if (membershipType.equals("Platinum")) return " ⭐⭐⭐";
        if (membershipType.equals("Gold")) return " ⭐⭐";
        return " ⭐";
    }

    public static int getTotalMembers() { return totalMembers; }
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public int getRegistrationYear() { return registrationYear; }
    public String getMembershipType() { return membershipType; }

    public void setName(String name) { validateName(this.name); this.name = name; }
    public void setEmail(String email) { validateEmail(this.email); this.email = email; }
    public void setPhoneNumber(String phoneNumber) { validatePhone(this.phoneNumber); this.phoneNumber = phoneNumber; }
    public void setRegistrationYear(int registrationYear) { validateRegistrationYear(this.registrationYear); this.registrationYear = registrationYear; }
    public void setMembershipType(String membershipType) { validateMembershipType(this.membershipType); this.membershipType = membershipType; }
}
