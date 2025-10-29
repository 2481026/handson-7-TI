public class AccessModifiersPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Access Modifiers & Encapsulation
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * access modifiers, encapsulation, dan data protection.
         */

        // ===== MASALAH DENGAN PUBLIC VARIABLES =====
        System.out.println("=== MASALAH DENGAN PUBLIC VARIABLES ===");

        BadExample be = new BadExample("Jessica Shabrina", 25, 5000000, "jessica@example.com");
        System.out.println("Sebelum data diubah:");
        System.out.println(be.name + ", " + be.age + ", " + be.salary + ", " + be.email);

        // Merusak data dari luar
        be.age = 10;
        be.salary = -100000;
        be.email = "invalid-email";

        System.out.println("Setelah data diubah langsung dari luar:");
        System.out.println(be.name + ", " + be.age + ", " + be.salary + ", " + be.email);

        // ===== ENCAPSULATION SOLUTION =====
        System.out.println("\n=== ENCAPSULATION SOLUTION ===");

        GoodExample ge = new GoodExample("Jessica Shabrina", 30, 7000000, "jessica.shabrina@example.com");
        System.out.println("Awal data:");
        System.out.println(ge.getName() + ", " + ge.getAge() + ", " + ge.getSalary() + ", " + ge.getEmail());

        // Set data dengan validasi
        ge.setAge(35);
        ge.setSalary(9000000);
        ge.setEmail("jessica.shabrina@domain.com");
        ge.setName("Jessica S.");

        System.out.println("Data setelah setter valid:");
        System.out.println(ge.getName() + ", " + ge.getAge() + ", " + ge.getSalary() + ", " + ge.getEmail());

        // Cek business methods
        System.out.println("Apakah usia pensiun? " + ge.isRetirementAge());
        System.out.println("Perhitungan pajak: Rp" + ge.calculateTax());

        // ===== ACCESS MODIFIER COMBINATIONS =====
        System.out.println("\n=== ACCESS MODIFIER COMBINATIONS ===");

        AccessModifierDemo amd = new AccessModifierDemo();
        amd.testAccess();

        // ===== GETTER/SETTER BEST PRACTICES =====
        System.out.println("\n=== GETTER/SETTER BEST PRACTICES ===");

        BankAccountSecure account = new BankAccountSecure("1234567890", 1000000, "1234");
        System.out.println("No akun: " + account.getAccountNumber());
        System.out.println("Status akun: " + account.getAccountStatus());

        account.deposit(500000);
        account.withdraw(200000, "1234");
        account.checkBalance("1234");
        account.changePin("1234", "5678");
        account.deposit(100000);
        account.checkBalance("5678");
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan class BadExample (dengan public variables)
class BadExample {
    public String name;
    public int age;
    public double salary;
    public String email;

    // Constructor sederhana
    public BadExample(String name, int age, double salary, String email) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.email = email;
    }
}

// Implementasikan class GoodExample (dengan encapsulation)
class GoodExample {
    private String name;
    private int age;
    private double salary;
    private String email;

    // Constructor
    public GoodExample(String name, int age, double salary, String email) {
        setName(name);
        setAge(age);
        setSalary(salary);
        setEmail(email);
    }

    // Getter methods
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public double getSalary() {
        return salary;
    }
    public String getEmail() {
        return email;
    }

    // Setter methods dengan validation
    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Nama tidak valid!");
        }
    }

    public void setAge(int age) {
        if (age >= 17 && age <= 65) {
            this.age = age;
        } else {
            System.out.println("Usia harus antara 17-65!");
        }
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Gaji harus positif!");
        }
    }

    public void setEmail(String email) {
        if (validateEmail(email)) {
            this.email = email;
        } else {
            System.out.println("Email tidak valid!");
        }
    }

    // Business methods
    private boolean validateEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public boolean isRetirementAge() {
        return age >= 60;
    }

    public double calculateTax() {
        return salary * 0.1; // 10% pajak sederhana
    }
}

// Implementasikan class BankAccountSecure
class BankAccountSecure {
    private String accountNumber;
    private double balance;
    private String pin;
    private boolean isLocked;

    // Constructor
    public BankAccountSecure(String accountNumber, double balance, String pin) {
        this.accountNumber = accountNumber;
        this.balance = balance > 0 ? balance : 0;
        this.pin = pin;
        this.isLocked = false;
    }

    // Public interface methods
    public void deposit(double amount) {
        if (isValidAmount(amount)) {
            balance += amount;
            System.out.println("Deposit berhasil: Rp" + amount);
        } else {
            System.out.println("Deposit gagal, nominal tidak valid.");
        }
    }

    public void withdraw(double amount, String pin) {
        if (isLocked) {
            System.out.println("Akun terkunci!");
            return;
        }
        if (validatePin(pin)) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Penarikan berhasil: Rp" + amount);
            } else {
                System.out.println("Penarikan gagal: saldo tidak cukup.");
            }
        } else {
            System.out.println("PIN salah.");
        }
    }

    public void checkBalance(String pin) {
        if (validatePin(pin)) {
            System.out.println("Saldo saat ini: Rp" + balance);
        } else {
            System.out.println("PIN salah.");
        }
    }

    public void changePin(String oldPin, String newPin) {
        if (validatePin(oldPin)) {
            this.pin = newPin;
            System.out.println("PIN berhasil diubah.");
        } else {
            System.out.println("PIN lama salah.");
        }
    }

    // Private helper methods
    private boolean validatePin(String pin) {
        if (!this.pin.equals(pin)) {
            lockAccount();
            return false;
        }
        return true;
    }

    private void lockAccount() {
        isLocked = true;
        System.out.println("Akun dikunci karena salah PIN!");
    }

    private boolean isValidAmount(double amount) {
        return amount > 0;
    }

    // Read-only properties
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountStatus() {
        return isLocked ? "Terkunci" : "Aktif";
    }

    // Write-only property (contoh)
    public void setSecurityLevel(int level) {
        System.out.println("Security level diubah menjadi " + level);
    }
}

// Implementasikan class AccessModifierDemo
class AccessModifierDemo {
    private String privateField = "Private";
    protected String protectedField = "Protected";
    String defaultField = "Default";
    public String publicField = "Public";

    private void privateMethod() {
        System.out.println("Private method called");
    }

    protected void protectedMethod() {
        System.out.println("Protected method called");
    }

    void defaultMethod() {
        System.out.println("Default method called");
    }

    public void publicMethod() {
        System.out.println("Public method called");
    }

    // Method untuk test accessibility dari dalam class
    public void testAccess() {
        System.out.println("Testing AccessModifierDemo fields:");
        System.out.println(privateField);
        System.out.println(protectedField);
        System.out.println(defaultField);
        System.out.println(publicField);

        System.out.println("\nTesting AccessModifierDemo methods:");
        privateMethod();
        protectedMethod();
        defaultMethod();
        publicMethod();
    }
}