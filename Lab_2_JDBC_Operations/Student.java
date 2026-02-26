public class Student {
    private int id;
    private String name;
    private int marks;
    private double walletBalance;

    // Constructor
    public Student(int id, String name, int marks, double walletBalance) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.walletBalance = walletBalance;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getMarks() { return marks; }
    public double getWalletBalance() { return walletBalance; }

    @Override
    public String toString() {
        return "Student [ID=" + id + ", Name=" + name + ", Marks=" + marks + ", Balance=" + walletBalance + "]";
    }
}