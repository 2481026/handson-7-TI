import java.time.LocalDate;

public class ConstructorPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Constructors
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * constructors, constructor overloading, dan keyword this.
         */

        // ===== DEFAULT VS CUSTOM CONSTRUCTOR =====
        System.out.println("=== DEFAULT VS CUSTOM CONSTRUCTOR ===");

        // Demonstrasikan penggunaan default constructor
        SimpleClass s1 = new SimpleClass();
        System.out.println("SimpleClass object dibuat dengan default constructor.");

        // ===== CONSTRUCTOR OVERLOADING =====
        System.out.println("\n=== CONSTRUCTOR OVERLOADING ===");

        Product p1 = new Product("P001", "Laptop", "Laptop Gaming 16GB RAM", 15000000, "Elektronik", 10, "PT Techindo");
        Product p2 = new Product("P002", "Mouse", 250000);
        Product p3 = new Product(p1);
        Product p4 = new Product();

        p1.displayProductInfo();
        p2.displayProductInfo();
        p3.displayProductInfo();
        p4.displayProductInfo();

        p1.updateStock(5);
        p1.applyDiscount(10);
        System.out.println("Tersedia: " + p1.isAvailable());

        // ===== KEYWORD THIS =====
        System.out.println("\n=== KEYWORD THIS ===");

        Employee e1 = new Employee("E001", "Jessica", "Shabrina", "IT", "Developer", 8000000, LocalDate.of(2022, 5, 10));
        e1.getEmployeeInfo();
        e1.giveRaise(10);
        e1.getEmployeeInfo();

        // Demonstrasi penggunaan this dalam constructor lain
        Employee e2 = new Employee("E002", "Axel");
        e2.getEmployeeInfo();

        // ===== CONSTRUCTOR CHAINING =====
        System.out.println("\n=== CONSTRUCTOR CHAINING ===");

        Employee e3 = new Employee("E003", "Maximus", "Ronaldo", "Finance");
        e3.getEmployeeInfo();

        // ===== INITIALIZATION ORDER =====
        System.out.println("\n=== INITIALIZATION ORDER ===");

        InitializationDemo demo = new InitializationDemo();
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan class SimpleClass (tanpa custom constructor)
class SimpleClass {
    // Hanya instance variables, tanpa constructor
    String message = "Hello from SimpleClass!";
}

// Implementasikan class Product dengan constructor overloading
class Product {
    // Instance variables
    String productId;
    String name;
    String description;
    double price;
    String category;
    int inStock;
    String supplier;

    // Constructor 1: Full parameters
    public Product(String productId, String name, String description, double price, String category, int inStock, String supplier) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.inStock = inStock;
        this.supplier = supplier;
    }

    // Constructor 2: Essential parameters only
    public Product(String productId, String name, double price) {
        this(productId, name, "No description", price, "General", 0, "Unknown");
    }

    // Constructor 3: Copy constructor
    public Product(Product other) {
        this(other.productId, other.name, other.description, other.price, other.category, other.inStock, other.supplier);
    }

    // Constructor 4: Default constructor with default values
    public Product() {
        this("UNKNOWN", "Unnamed Product", "Default product", 0.0, "None", 0, "N/A");
    }

    // Methods
    public void displayProductInfo() {
        System.out.println("Produk: " + name + " (" + productId + "), Harga: Rp" + price + ", Stok: " + inStock + ", Kategori: " + category);
    }

    public void updateStock(int quantity) {
        this.inStock += quantity;
        System.out.println("Stok produk " + name + " diperbarui: " + inStock);
    }

    public void applyDiscount(double percentage) {
        this.price -= (this.price * percentage / 100);
        System.out.println("Diskon " + percentage + "% diterapkan ke " + name + ". Harga baru: Rp" + price);
    }

    public boolean isAvailable() {
        return inStock > 0;
    }
}

// Implementasikan class Employee dengan constructor chaining
class Employee {
    // Instance variables
    String employeeId;
    String firstName;
    String lastName;
    String department;
    String position;
    double salary;
    LocalDate hireDate;

    // Constructor 1: Full
    public Employee(String employeeId, String firstName, String lastName, String department, String position, double salary, LocalDate hireDate) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // Constructor 2: Partial - calls full using this()
    public Employee(String employeeId, String firstName) {
        this(employeeId, firstName, "Unknown", "General", "Staff", 5000000, LocalDate.now());
    }

    // Constructor 3: Another chaining
    public Employee(String employeeId, String firstName, String lastName, String department) {
        this(employeeId, firstName, lastName, department, "Officer", 6000000, LocalDate.of(2024, 1, 1));
    }

    // Methods
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public int calculateYearsOfService() {
        return LocalDate.now().getYear() - hireDate.getYear();
    }

    public void getEmployeeInfo() {
        System.out.println("Pegawai: " + getFullName() + " (" + employeeId + ")");
        System.out.println("Departemen: " + department + ", Jabatan: " + position);
        System.out.println("Gaji: Rp" + salary + ", Tahun Masuk: " + hireDate + " (" + calculateYearsOfService() + " tahun)");
    }

    public void giveRaise(double percentage) {
        this.salary += (this.salary * percentage / 100);
        System.out.println(getFullName() + " mendapat kenaikan gaji sebesar " + percentage + "%. Gaji baru: Rp" + salary);
    }
}

// Implementasikan class InitializationDemo
class InitializationDemo {
    // Instance variables
    String message = initMessage();
    int number = initNumber();

    // Constructor
    public InitializationDemo() {
        System.out.println("Constructor dipanggil setelah inisialisasi variabel instance.");
    }

    private String initMessage() {
        System.out.println("Inisialisasi variabel message...");
        return "Hello Initialization!";
    }

    private int initNumber() {
        System.out.println("Inisialisasi variabel number...");
        return 42;
    }
}
