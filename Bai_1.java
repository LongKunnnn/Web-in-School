import java.util.Scanner;

class Employee {
    protected String name;
    protected int age;
    protected double salary;

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public double calculateSalary() {
        return 0;
    }

    public void displayInfo() {
        System.out.println("Họ tên: " + name);
        System.out.println("Tuổi: " + age);
        System.out.println("Lương: " + salary);
    }
}

class OfficeEmployee extends Employee {
    private int workingDays;
    private static final double DAILY_SALARY = 100;

    public OfficeEmployee(String name, int age, int workingDays) {
        super(name, age);
        this.workingDays = workingDays;
    }

    @Override
    public double calculateSalary() {
        salary = workingDays * DAILY_SALARY;
        return salary;
    }
}

class TechnicalEmployee extends Employee {
    private int workingHours;
    private double hourlyWage;

    public TechnicalEmployee(String name, int age, int workingHours, double hourlyWage) {
        super(name, age);
        this.workingHours = workingHours;
        this.hourlyWage = hourlyWage;
    }

    @Override
    public double calculateSalary() {
        salary = workingHours * hourlyWage;
        return salary;
    }
}

public class Bai_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Nhập thông tin nhân viên văn phòng ===");
        System.out.print("Họ tên: ");
        String name1 = sc.nextLine();
        System.out.print("Tuổi: ");
        int age1 = sc.nextInt();
        System.out.print("Số ngày làm việc: ");
        int days = sc.nextInt();

        OfficeEmployee officeEmp = new OfficeEmployee(name1, age1, days);
        officeEmp.calculateSalary();
        System.out.println("\n--- Thông tin nhân viên văn phòng ---");
        officeEmp.displayInfo();

        sc.nextLine();
        System.out.println("\n=== Nhập thông tin nhân viên kỹ thuật ===");
        System.out.print("Họ tên: ");
        String name2 = sc.nextLine();
        System.out.print("Tuổi: ");
        int age2 = sc.nextInt();
        System.out.print("Số giờ làm việc: ");
        int hours = sc.nextInt();
        System.out.print("Tiền công theo giờ: ");
        double wage = sc.nextDouble();

        TechnicalEmployee techEmp = new TechnicalEmployee(name2, age2, hours, wage);
        techEmp.calculateSalary();
        System.out.println("\n--- Thông tin nhân viên kỹ thuật ---");
        techEmp.displayInfo();

        sc.close();
    }
}
