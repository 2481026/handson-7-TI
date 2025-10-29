import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator; // Import untuk sorting

public class LibraryManagementSystem {
    public static void main(String[] args) {
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");
        // Buat Library dengan maksimal 3 buku per member, periode pinjam 14 hari
        Library myLibrary = new Library("Central Library", 3, 14);

        // --- Inisialisasi Buku ---
        Book book1 = new Book("978-3-16-148410-0", "Java Programming", "John Doe", "TechPress", 2015, BookCategory.SCIENCE);
        Book book2 = new Book("978-1-40-289462-6", "World History", "Alice Smith", "HistoryPub", 2005, BookCategory.HISTORY);
        Book book3 = new Book("978-0-12-345678-9", "Fictional Tales", "Jane Austen", "FictionHouse", 1995, BookCategory.FICTION);
        Book book4 = new Book("978-0-12-345678-8", "Another Java Book", "John Doe", "TechPress", 2018, BookCategory.SCIENCE);


        myLibrary.addBook(book1);
        myLibrary.addBook(book2);
        myLibrary.addBook(book3);
        myLibrary.addBook(book4); // Tambahkan buku ke-4

        // --- Inisialisasi Member ---
        Member member1 = new Member("M001", "Jessica Shabrina", "jessica@example.com", "081234567890", "Jakarta", MembershipType.STUDENT);
        Member member2 = new Member("M002", "Michael", "michael@example.com", "081298765432", "Bandung", MembershipType.FACULTY);

        myLibrary.registerMember(member1);
        myLibrary.registerMember(member2);

        System.out.println("\n=== BOOK OPERATIONS ===");
        // Demonstrasi search, borrow, dan return individual (sebelum sistem peminjaman)
        ArrayList<Book> searchResults = myLibrary.searchBooks("Java Programming");
        if (!searchResults.isEmpty()) {
            Book foundBook = searchResults.get(0);
            foundBook.displayBookInfo();
            // foundBook.borrowBook(); // Jangan lakukan di sini untuk menghindari inkonsistensi dengan borrowRecords
            // foundBook.returnBook(); // Sama, jangan lakukan di sini
        }

        System.out.println("\n=== MEMBER OPERATIONS ===");
        member1.upgradeMembership();
        System.out.println(member1.getName() + " membership duration: " + member1.calculateMembershipDuration() + " days");
        // Gunakan myLibrary.maxBooksPerMember untuk akurasi
        System.out.println(member1.getName() + " can borrow more? " + (myLibrary.getBooksBorrowedByMember(member1.getMemberId()).size() < myLibrary.getMaxBooksPerMember()));


        System.out.println("\n=== BORROWING SYSTEM ===");
        // Peminjaman
        myLibrary.borrowBook("M001", book1.getIsbn()); // Jessica pinjam Java Programming
        myLibrary.borrowBook("M002", book2.getIsbn()); // Michael pinjam World History
        myLibrary.borrowBook("M001", book3.getIsbn()); // Jessica pinjam Fictional Tales
        myLibrary.borrowBook("M001", book4.getIsbn()); // Jessica pinjam Another Java Book

        // Batas pinjaman
        System.out.println("\nTrying to borrow an extra book for M001...");
        myLibrary.borrowBook("M001", book2.getIsbn()); // Harusnya gagal karena sudah mencapai batas 3

        // Pengembalian
        System.out.println("\nReturning books...");
        myLibrary.returnBook("M001", book1.getIsbn()); // Jessica kembalikan Java Programming
        myLibrary.returnBook("M002", book2.getIsbn()); // Michael kembalikan World History

        System.out.println("\n=== REPORTING ===");
        myLibrary.generatePopularBooksReport();
        myLibrary.generateActiveMembersReport();
        myLibrary.generateOverdueReport();
        myLibrary.displayLibraryStats();

        System.out.println("\n=== ADMIN FUNCTIONS ===");
        myLibrary.backup();
        myLibrary.maintenance();
    }
}

// ===== CLASS DEFINITIONS =====

class Book {
    private String isbn;
    private String title;
    private String author;
    private String publisher;
    private int yearPublished;
    private BookCategory category;
    private boolean isAvailable;
    private int borrowCount;

    static int totalBooks = 0;

    public Book(String isbn, String title, String author, String publisher, int yearPublished, BookCategory category) {
        if (!LibraryUtils.isValidISBN(isbn)) throw new IllegalArgumentException("Invalid ISBN format.");
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.yearPublished = yearPublished;
        this.category = category;
        this.isAvailable = true;
        this.borrowCount = 0;
        totalBooks++;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public boolean isAvailable() { return isAvailable; }
    public int getBorrowCount() { return borrowCount; }

    // Dipanggil hanya dari sistem Library
    public void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            borrowCount++;
            // System.out.println(title + " borrowed successfully."); // Pindahkan output ke Library
        } else {
            System.out.println(title + " is not available.");
        }
    }

    // Dipanggil hanya dari sistem Library
    public void returnBook() {
        isAvailable = true;
        // System.out.println(title + " returned successfully."); // Pindahkan output ke Library
    }

    public void displayBookInfo() {
        System.out.println(title + " by " + author + " (" + yearPublished + ") - Category: " + category + " - Available: " + isAvailable);
    }
}

class Member {
    private String memberId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private LocalDate joinDate;
    private MembershipType membershipType;
    private boolean isActive;

    static int totalMembers = 0;
    // static final int MAX_BOOKS_ALLOWED = 5; // Dihapus, batas ditentukan di class Library

    public Member(String memberId, String name, String email, String phone, String address, MembershipType membershipType) {
        this.memberId = memberId;
        this.name = name;
        if (!LibraryUtils.isValidEmail(email)) throw new IllegalArgumentException("Invalid email format.");
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.joinDate = LocalDate.now();
        this.membershipType = membershipType;
        this.isActive = true;
        totalMembers++;
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public boolean isActive() { return isActive; }
    public MembershipType getMembershipType() { return membershipType; }

    // Logika peminjaman harus ada di Library untuk mengecek batas buku pinjaman library
    public boolean canBorrowMore() { return true; } // Dibiarkan sebagai placeholder atau dihapus

    public long calculateMembershipDuration() {
        return ChronoUnit.DAYS.between(joinDate, LocalDate.now());
    }

    public void upgradeMembership() {
        if (membershipType == MembershipType.STUDENT) membershipType = MembershipType.FACULTY;
        else if (membershipType == MembershipType.PUBLIC) membershipType = MembershipType.STUDENT;
        System.out.println(name + " upgraded membership to " + membershipType);
    }
}

class BorrowRecord {
    private String recordId;
    private String memberId;
    private String isbn;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate; // Defaultnya null
    private double fine;

    static int totalRecords = 0;

    public BorrowRecord(String recordId, String memberId, String isbn, int loanPeriodDays) {
        this.recordId = recordId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(loanPeriodDays);
        this.returnDate = null;
        this.fine = 0.0;
        totalRecords++;
    }

    public String getMemberId() { return memberId; }
    public String getIsbn() { return isbn; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; } // *** GETTER DIBUTUHKAN ***

    public boolean isOverdue() {
        // Cek jika returnDate masih null dan hari ini sudah melewati dueDate
        if (returnDate == null) return LocalDate.now().isAfter(dueDate);

        // Cek jika returnDate sudah diset, dan returnDate melewati dueDate
        return returnDate.isAfter(dueDate);
    }

    public void returnBook() {
        this.returnDate = LocalDate.now();
        this.fine = calculateFine();
    }

    public double calculateFine() {
        if (returnDate == null || returnDate.isBefore(dueDate) || returnDate.isEqual(dueDate)) return 0;

        long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        return overdueDays > 0 ? overdueDays * Library.FINE_PER_DAY : 0;
    }

    public void extendLoan(int days) {
        // Hanya bisa diperpanjang jika belum dikembalikan
        if (returnDate == null) {
            this.dueDate = this.dueDate.plusDays(days);
            System.out.println("Loan extended. New due date: " + this.dueDate);
        } else {
            System.out.println("Cannot extend loan for a returned book.");
        }
    }
}

class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<BorrowRecord> borrowRecords;

    static String libraryName;
    static final double FINE_PER_DAY = 2.0;

    private int maxBooksPerMember;
    private int loanPeriodDays;

    public Library(String name, int maxBooksPerMember, int loanPeriodDays) {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.borrowRecords = new ArrayList<>();
        libraryName = name;
        this.maxBooksPerMember = maxBooksPerMember;
        this.loanPeriodDays = loanPeriodDays;
    }

    public int getMaxBooksPerMember() { return maxBooksPerMember; }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    // Helper untuk mendapatkan list buku yang sedang dipinjam member
    public ArrayList<BorrowRecord> getBooksBorrowedByMember(String memberId) {
        ArrayList<BorrowRecord> currentBorrows = new ArrayList<>();
        for (BorrowRecord r : borrowRecords) {
            if (r.getMemberId().equals(memberId) && r.getReturnDate() == null) {
                currentBorrows.add(r);
            }
        }
        return currentBorrows;
    }

    public ArrayList<Book> searchBooks(String query) {
        ArrayList<Book> results = new ArrayList<>();
        String lowerCaseQuery = query.toLowerCase();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(lowerCaseQuery) ||
                    b.getIsbn().contains(lowerCaseQuery)) {
                results.add(b);
            }
        }
        return results;
    }

    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Member registered: " + member.getName());
    }

    public Member getMemberById(String memberId) {
        for (Member m : members) if (m.getMemberId().equals(memberId)) return m;
        return null;
    }

    public void borrowBook(String memberId, String isbn) {
        Member member = getMemberById(memberId);
        Book book = null;
        for (Book b : books) if (b.getIsbn().equals(isbn)) book = b;

        if (member == null) {
            System.out.println("Error: Member ID " + memberId + " not found.");
            return;
        }

        if (book == null) {
            System.out.println("Error: Book ISBN " + isbn + " not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Error: " + book.getTitle() + " is currently not available.");
            return;
        }

        if (getBooksBorrowedByMember(memberId).size() >= maxBooksPerMember) {
            System.out.println("Error: Member " + member.getName() + " has reached the maximum book limit (" + maxBooksPerMember + ").");
            return;
        }

        // Semua pengecekan lolos, lakukan peminjaman
        book.borrowBook();
        // ID record dibuat berdasarkan totalRecords (untuk contoh sederhana)
        String recordId = "R" + String.format("%04d", BorrowRecord.totalRecords + 1);
        BorrowRecord record = new BorrowRecord(recordId, memberId, isbn, loanPeriodDays);
        borrowRecords.add(record);
        System.out.println("SUCCESS: " + book.getTitle() + " borrowed by " + member.getName() + ". Due Date: " + record.getDueDate());
    }

    // Perbaikan utama ada di sini
    public void returnBook(String memberId, String isbn) {
        // Cari record peminjaman yang cocok dan belum dikembalikan (returnDate masih null)
        for (BorrowRecord r : borrowRecords) {
            // Menggunakan getter getReturnDate()
            if (r.getMemberId().equals(memberId) && r.getIsbn().equals(isbn) && r.getReturnDate() == null) {
                r.returnBook();

                // Cari buku dan tandai sebagai tersedia
                for (Book b : books) {
                    if (b.getIsbn().equals(isbn)) {
                        b.returnBook();
                        break;
                    }
                }

                // Tampilkan denda
                double fine = r.calculateFine();
                if (fine > 0) {
                    System.out.println("SUCCESS: Book " + isbn + " returned by " + memberId + ". Fine incurred: $" + String.format("%.2f", fine));
                } else {
                    System.out.println("SUCCESS: Book " + isbn + " returned by " + memberId + ". No fine incurred.");
                }
                return; // Hentikan pencarian record setelah record ditemukan dan diproses
            }
        }
        System.out.println("Error: No active borrow record found for Member " + memberId + " and Book " + isbn);
    }

    public void generatePopularBooksReport() {
        System.out.println("\n--- POPULAR BOOKS REPORT ---");
        // Urutkan buku berdasarkan borrowCount secara menurun
        books.sort(Comparator.comparing(Book::getBorrowCount).reversed());

        for (int i = 0; i < Math.min(5, books.size()); i++) {
            Book b = books.get(i);
            System.out.println((i + 1) + ". " + b.getTitle() + " borrowed " + b.getBorrowCount() + " times");
        }
    }

    public void generateActiveMembersReport() {
        System.out.println("\n--- ACTIVE MEMBERS REPORT ---");
        for (Member m : members) {
            if (m.isActive()) {
                long days = m.calculateMembershipDuration();
                System.out.println(m.getName() + " (ID: " + m.getMemberId() + ") - Joined " + days + " days ago.");
            }
        }
    }

    public void generateOverdueReport() {
        System.out.println("\n--- OVERDUE REPORT ---");
        boolean found = false;
        for (BorrowRecord r : borrowRecords) {
            // Laporan hanya untuk buku yang belum dikembalikan (returnDate == null) dan overdue
            if (r.getReturnDate() == null && r.isOverdue()) {
                System.out.println("Member " + r.getMemberId() + " has overdue book " + r.getIsbn() + ". Due Date: " + r.getDueDate());
                found = true;
            }
        }
        if (!found) System.out.println("No currently overdue books.");
    }

    public void displayLibraryStats() {
        System.out.println("\n--- LIBRARY STATISTICS ---");
        System.out.println("Library: **" + libraryName + "**");
        System.out.println("Total Books in Catalog: " + books.size() + " (Static: " + Book.totalBooks + ")");
        System.out.println("Total Registered Members: " + members.size() + " (Static: " + Member.totalMembers + ")");
        System.out.println("Maximum Books per Member: " + maxBooksPerMember);
        System.out.println("Fine per Day: $" + FINE_PER_DAY);
    }

    public void backup() { System.out.println("\nBackup completed. Data saved successfully."); }
    public void maintenance() { System.out.println("Library system maintenance done. All systems checked."); }
}

class LibraryUtils {
    private LibraryUtils() { }

    // Format ISBN standar: 978-X-XX-XXXXXX-X atau 978-XX-XXXX-XXX-X
    public static boolean isValidISBN(String isbn) {
        // Cek dasar. RegEx di sini sangat ketat, mungkin perlu dilonggarkan
        return isbn != null && isbn.matches("\\d{3}-\\d{1,5}-\\d{1,7}-\\d{1,7}-\\d{1}");
    }

    public static boolean isValidEmail(String email) {
        // Cek dasar. Bisa menggunakan RegEx yang lebih kompleks, tapi ini cukup untuk contoh
        return email != null && email.contains("@") && email.contains(".") && email.length() > 5;
    }
}

enum BookCategory {
    FICTION, NON_FICTION, SCIENCE, HISTORY, BIOGRAPHY
}

enum MembershipType {
    STUDENT, FACULTY, PUBLIC
}