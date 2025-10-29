public class StaticVsInstancePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Static vs Instance
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * perbedaan static dan instance members, kapan menggunakan masing-masing.
         */

        // ===== STATIC VARIABLES DEMO =====
        System.out.println("=== STATIC VARIABLES DEMO ===");

        Counter c1 = new Counter("Counter 1");
        Counter c2 = new Counter("Counter 2");
        Counter c3 = new Counter("Counter 3");

        System.out.println("Global Count: " + Counter.getGlobalCount());
        c1.displayCounterInfo();
        c2.displayCounterInfo();
        c3.displayCounterInfo();

        // ===== STATIC METHODS DEMO =====
        System.out.println("\n=== STATIC METHODS DEMO ===");

        System.out.println("Circle area radius 5: " + MathUtils.calculateCircleArea(5));
        System.out.println("Distance (0,0) to (3,4): " + MathUtils.calculateDistance(0, 0, 3, 4));
        System.out.println("Is 17 prime? " + MathUtils.isPrime(17));
        System.out.println("Factorial 5: " + MathUtils.factorial(5));
        System.out.println("2^8 = " + MathUtils.power(2, 8));
        MathUtils.displayAppInfo();

        // ===== STATIC VS INSTANCE COMPARISON =====
        System.out.println("\n=== STATIC VS INSTANCE COMPARISON ===");
        System.out.println("Global count shared: " + Counter.getGlobalCount());
        System.out.println("c1 instance count: " + c1.getInstanceCount());
        System.out.println("c2 instance count: " + c2.getInstanceCount());

        // ===== STATIC INITIALIZATION =====
        System.out.println("\n=== STATIC INITIALIZATION ===");
        System.out.println("Database connections initialized: " + DatabaseConnection.getActiveConnectionCount());

        DatabaseConnection db1 = DatabaseConnection.getConnection();
        db1.connect();
        DatabaseConnection db2 = DatabaseConnection.getConnection();
        db2.connect();

        System.out.println("Active connections after connect: " + DatabaseConnection.getActiveConnectionCount());
        db1.disconnect();
        db2.disconnect();
        System.out.println("Active connections after disconnect: " + DatabaseConnection.getActiveConnectionCount());

        // ===== BEST PRACTICES =====
        System.out.println("\n=== BEST PRACTICES ===");

        Student.setUniversityName("Tech University");
        Student s1 = new Student("S001", "Jessica Shabrina", "Computer Science", 3.8);
        Student s2 = new Student("S002", "Michael", "Mathematics", 3.5);

        System.out.println("Total students: " + Student.getTotalStudents());
        s1.displayStudentInfo();
        s2.displayStudentInfo();
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan class Counter dengan static dan instance counters
class Counter {
    static int globalCount = 0;
    static final String APP_NAME = "CounterApp";

    int instanceCount = 0;
    String counterName;

    static {
        System.out.println("Static block: Initializing Counter class...");
    }

    public Counter(String counterName) {
        this.counterName = counterName;
        globalCount++;
        instanceCount++;
    }

    static int getGlobalCount() {
        return globalCount;
    }

    static void resetGlobalCount() {
        globalCount = 0;
        System.out.println("Global count reset.");
    }

    static void displayAppInfo() {
        System.out.println("App Name: " + APP_NAME);
    }

    int getInstanceCount() {
        return instanceCount;
    }

    void incrementInstance() {
        instanceCount++;
    }

    void displayCounterInfo() {
        System.out.println(counterName + " - Instance Count: " + instanceCount + ", Global Count: " + globalCount);
    }
}

// Implementasikan class MathUtils dengan static utility methods
class MathUtils {
    static final double PI = 3.1415926535;
    static final double E = 2.718281828;

    private MathUtils() {
        // Private constructor to prevent instantiation
    }

    static double calculateCircleArea(double radius) {
        return PI * radius * radius;
    }

    static double calculateDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    static double power(double base, int exponent) {
        double result = 1;
        for (int i = 0; i < exponent; i++) result *= base;
        return result;
    }

    static void displayAppInfo() {
        System.out.println("MathUtils class loaded. PI: " + PI + ", E: " + E);
    }
}

// Implementasikan class DatabaseConnection dengan static connection pool
class DatabaseConnection {
    static int maxConnections = 10;
    static int activeConnections = 0;
    static boolean isInitialized = false;

    String connectionId;
    boolean isConnected;
    String database;

    static {
        System.out.println("Static block: Initializing database connection pool...");
        isInitialized = true;
        activeConnections = 0;
    }

    private DatabaseConnection(String connectionId) {
        this.connectionId = connectionId;
        this.isConnected = false;
        this.database = "MainDB";
    }

    static DatabaseConnection getConnection() {
        if (activeConnections < maxConnections) {
            activeConnections++;
            return new DatabaseConnection("Conn-" + activeConnections);
        } else {
            System.out.println("Max connections reached.");
            return null;
        }
    }

    static void closeAllConnections() {
        activeConnections = 0;
        System.out.println("All connections closed.");
    }

    static int getActiveConnectionCount() {
        return activeConnections;
    }

    void connect() {
        if (!isConnected) {
            isConnected = true;
            System.out.println(connectionId + " connected to " + database);
        }
    }

    void disconnect() {
        if (isConnected) {
            isConnected = false;
            activeConnections--;
            System.out.println(connectionId + " disconnected from " + database);
        }
    }

    void executeQuery(String query) {
        if (isConnected) {
            System.out.println("Executing query: " + query);
        } else {
            System.out.println(connectionId + " is not connected.");
        }
    }
}

// Implementasikan class Student dengan mixed static/instance
class Student {
    static String universityName;
    static int totalStudents = 0;

    String studentId;
    String name;
    String major;
    double gpa;

    public Student(String studentId, String name, String major, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
        totalStudents++;
    }

    static int getTotalStudents() {
        return totalStudents;
    }

    static void setUniversityName(String name) {
        universityName = name;
    }

    static String getUniversityName() {
        return universityName;
    }

    void updateGPA(double newGPA) {
        this.gpa = newGPA;
    }

    void displayStudentInfo() {
        System.out.println("Student: " + name + " (" + studentId + "), Major: " + major + ", GPA: " + gpa + ", University: " + universityName);
    }

    boolean isHonorStudent() {
        return gpa >= 3.5;
    }
}
