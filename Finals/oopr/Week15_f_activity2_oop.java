package com.mycompany.week15_f_activity2_oop;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Week15_f_activity2_oop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("\nChoose program (1-10) or 0 to Exit: ");

            String input = sc.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number from 0 to 10.");
                continue;
            }

            System.out.println();
            switch (choice) {
                case 1:  AnimalDemo.main(args); break;
                case 2:  ShapeDemo.main(args); break;
                case 3:  EmployeeDemo.main(args); break;
                case 4:  DeliveryDemo.main(args); break;
                case 5:  StudentDemo.main(args); break;
                case 6:  RentalDemo.main(args); break;
                case 7:  BankDemo.main(args); break;
                case 8:  LibraryDemo.main(args); break;
                case 9:  CheckoutDemo.main(args); break;
                case 10: UtilityBillingDemo.main(args); break;
                case 0:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number from 0 to 10.");
            }
        }
    }
}

/* ---------- Shared formatting helper ---------- */
class Fmt {
    static String money(double v) {
        return "PHP " + String.format(Locale.US, "%,.2f", v);
    }

    // Prints whole numbers without decimals (200 -> "200"), otherwise 2 decimals.
    static String num(double v) {
        if (v == Math.floor(v)) {
            return String.format(Locale.US, "%,.0f", v);
        }
        return String.format(Locale.US, "%,.2f", v);
    }
}

/* =====================================================================
   PROGRAM 1: Animal Sound Simulator
   ===================================================================== */
abstract class Animal {
    private String name;

    public Animal(String name) {
        setName(name);
    }

    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name;
    }

    public abstract String makeSound();
}

class Dog extends Animal {
    public Dog(String name) { super(name); }

    @Override
    public String makeSound() { return "Bark"; }
}

class Cat extends Animal {
    public Cat(String name) { super(name); }

    @Override
    public String makeSound() { return "Meow"; }
}

class AnimalDemo {
    public static void main(String[] args) {
        System.out.println("--- Program 1: Animal Sound Simulator ---");
        Animal[] animals = { new Dog("Bruno"), new Cat("Luna") };
        for (Animal a : animals) {
            System.out.println(a.getName() + ": " + a.makeSound());
        }
    }
}

/* =====================================================================
   PROGRAM 2: Area Calculator
   ===================================================================== */
abstract class Shape {
    private String name;

    public Shape(String name) { this.name = name; }

    public String getName() { return name; }

    public abstract double calculateArea();

    // Dimension text shown in the output, e.g. "(5 × 4)"
    public abstract String getDimensions();
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Dimensions must be positive.");
        }
        this.length = length;
        this.width = width;
    }

    public double getLength() { return length; }
    public double getWidth() { return width; }

    @Override
    public double calculateArea() { return length * width; }

    @Override
    public String getDimensions() { return "(" + Fmt.num(length) + " x " + Fmt.num(width) + ")"; }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Circle");
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive.");
        }
        this.radius = radius;
    }

    public double getRadius() { return radius; }

    @Override
    public double calculateArea() { return Math.PI * radius * radius; }

    @Override
    public String getDimensions() { return "(radius " + Fmt.num(radius) + ")"; }
}

class ShapeDemo {
    public static void main(String[] args) {
        System.out.println("--- Program 2: Area Calculator ---");
        Shape[] shapes = { new Rectangle(5, 4), new Circle(3) };
        for (Shape s : shapes) {
            System.out.printf(Locale.US, "%s %s: %.2f%n", s.getName(), s.getDimensions(), s.calculateArea());
        }
    }
}

/* =====================================================================
   PROGRAM 3: Employee Pay Calculator
   ===================================================================== */
abstract class Employee {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }

    public abstract double calculatePay();

    // Extra text appended to the output line (empty by default)
    public String getPayDetails() { return ""; }
}

class SalariedEmployee extends Employee {
    private double fixedPay;

    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        if (fixedPay < 0) throw new IllegalArgumentException("Fixed pay cannot be negative.");
        this.fixedPay = fixedPay;
    }

    public double getFixedPay() { return fixedPay; }

    @Override
    public double calculatePay() { return fixedPay; }
}

class HourlyEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String employeeId, String name, double hoursWorked, double hourlyRate) {
        super(employeeId, name);
        if (hoursWorked < 0 || hourlyRate < 0) {
            throw new IllegalArgumentException("Hours and rate cannot be negative.");
        }
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double getHoursWorked() { return hoursWorked; }
    public double getHourlyRate() { return hourlyRate; }

    @Override
    public double calculatePay() { return hoursWorked * hourlyRate; }

    @Override
    public String getPayDetails() {
        return " (" + Fmt.num(hoursWorked) + " hours at PHP " + Fmt.num(hourlyRate) + " per hour)";
    }
}

class EmployeeDemo {
    public static void main(String[] args) {
        System.out.println("--- Program 3: Employee Pay Calculator ---");
        Employee[] employees = {
            new SalariedEmployee("E101", "Ana", 15000),
            new HourlyEmployee("E102", "Ben", 20, 200)
        };
        for (Employee e : employees) {
            System.out.println(e.getEmployeeId() + " | " + e.getName() + " | "
                    + Fmt.money(e.calculatePay()) + e.getPayDetails());
        }
    }
}

/* =====================================================================
   PROGRAM 4: Delivery Fee Calculator
   ===================================================================== */
abstract class Delivery {
    private String trackingNumber;

    public Delivery(String trackingNumber) { this.trackingNumber = trackingNumber; }

    public String getTrackingNumber() { return trackingNumber; }

    public abstract double calculateFee();

    public abstract String getTypeName();

    public String getFeeDetails() { return ""; }
}

class StandardDelivery extends Delivery {
    private double baseFee;

    public StandardDelivery(String trackingNumber, double baseFee) {
        super(trackingNumber);
        if (baseFee < 0) throw new IllegalArgumentException("Base fee cannot be negative.");
        this.baseFee = baseFee;
    }

    public double getBaseFee() { return baseFee; }

    @Override
    public double calculateFee() { return baseFee; }

    @Override
    public String getTypeName() { return "Standard"; }
}

class ExpressDelivery extends Delivery {
    private double baseFee;
    private double expressSurcharge;

    public ExpressDelivery(String trackingNumber, double baseFee, double expressSurcharge) {
        super(trackingNumber);
        if (baseFee < 0 || expressSurcharge < 0) {
            throw new IllegalArgumentException("Fees cannot be negative.");
        }
        this.baseFee = baseFee;
        this.expressSurcharge = expressSurcharge;
    }

    public double getBaseFee() { return baseFee; }
    public double getExpressSurcharge() { return expressSurcharge; }

    @Override
    public double calculateFee() { return baseFee + expressSurcharge; }

    @Override
    public String getTypeName() { return "Express"; }

    @Override
    public String getFeeDetails() {
        return " (PHP " + Fmt.num(baseFee) + " base fee plus PHP " + Fmt.num(expressSurcharge) + " surcharge)";
    }
}

class DeliveryDemo {
    public static void main(String[] args) {
        System.out.println("--- Program 4: Delivery Fee Calculator ---");
        Delivery[] deliveries = {
            new StandardDelivery("D101", 80),
            new ExpressDelivery("D102", 80, 50)
        };
        for (Delivery d : deliveries) {
            System.out.println(d.getTrackingNumber() + " | " + d.getTypeName() + " | "
                    + Fmt.money(d.calculateFee()) + d.getFeeDetails());
        }
    }
}

/* =====================================================================
   PROGRAM 5: Student Grade Calculator
   ===================================================================== */
abstract class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }

    // Shared validation for scores out of 100
    protected static double checkScore(double score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100.");
        }
        return score;
    }

    public abstract double calculateGrade();

    public abstract String getScoreDetails();
}

class LectureStudent extends Student {
    private double quizScore;
    private double examScore;

    public LectureStudent(String studentId, String name, double quizScore, double examScore) {
        super(studentId, name);
        this.quizScore = checkScore(quizScore);
        this.examScore = checkScore(examScore);
    }

    public double getQuizScore() { return quizScore; }
    public double getExamScore() { return examScore; }

    @Override
    public double calculateGrade() { return quizScore * 0.40 + examScore * 0.60; }

    @Override
    public String getScoreDetails() {
        return "(quiz " + Fmt.num(quizScore) + ", exam " + Fmt.num(examScore) + ")";
    }
}

class LabStudent extends Student {
    private double activityScore;
    private double practicalScore;

    public LabStudent(String studentId, String name, double activityScore, double practicalScore) {
        super(studentId, name);
        this.activityScore = checkScore(activityScore);
        this.practicalScore = checkScore(practicalScore);
    }

    public double getActivityScore() { return activityScore; }
    public double getPracticalScore() { return practicalScore; }

    @Override
    public double calculateGrade() { return activityScore * 0.50 + practicalScore * 0.50; }

    @Override
    public String getScoreDetails() {
        return "(activity " + Fmt.num(activityScore) + ", practical " + Fmt.num(practicalScore) + ")";
    }
}

class StudentDemo {
    public static void main(String[] args) {
        System.out.println("--- Program 5: Student Grade Calculator ---");
        Student[] students = {
            new LectureStudent("S101", "Mia", 80, 90),
            new LabStudent("S102", "Leo", 85, 95)
        };
        for (Student s : students) {
            System.out.printf(Locale.US, "%s | %s | %.2f %s%n",
                    s.getStudentId(), s.getName(), s.calculateGrade(), s.getScoreDetails());
        }
    }
}

/* =====================================================================
   PROGRAM 6: Vehicle Rental Billing System
   ===================================================================== */
abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;

    public RentalVehicle(String plateNumber, int rentalDays) {
        this.plateNumber = plateNumber;
        setRentalDays(rentalDays);
    }

    public String getPlateNumber() { return plateNumber; }
    public int getRentalDays() { return rentalDays; }

    public void setRentalDays(int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental period must be at least one day.");
        }
        this.rentalDays = rentalDays;
    }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {
    private static final double DAILY_RATE = 1500;

    public Car(String plateNumber, int rentalDays) { super(plateNumber, rentalDays); }

    @Override
    public double calculateRentalCost() { return DAILY_RATE * getRentalDays(); }
}

class Motorcycle extends RentalVehicle {
    private static final double DAILY_RATE = 600;
    private static final int DISCOUNT_MIN_DAYS = 3;
    private static final double DISCOUNT_RATE = 0.10;

    public Motorcycle(String plateNumber, int rentalDays) { super(plateNumber, rentalDays); }

    @Override
    public double calculateRentalCost() {
        double total = DAILY_RATE * getRentalDays();
        if (getRentalDays() >= DISCOUNT_MIN_DAYS) {
            total -= total * DISCOUNT_RATE;
        }
        return total;
    }
}

class Van extends RentalVehicle {
    private static final double DAILY_RATE = 2000;
    private static final double CLEANING_FEE = 500;

    public Van(String plateNumber, int rentalDays) { super(plateNumber, rentalDays); }

    @Override
    public double calculateRentalCost() { return DAILY_RATE * getRentalDays() + CLEANING_FEE; }
}

class RentalDemo {
    public static void main(String[] args) {
        System.out.println("--- Program 6: Vehicle Rental Billing System ---");
        RentalVehicle[] vehicles = {
            new Car("ABC-123", 3),
            new Motorcycle("MC-456", 3),
            new Van("VAN-789", 3)
        };

        double total = 0;
        StringBuilder line = new StringBuilder("Three days each: ");
        for (int i = 0; i < vehicles.length; i++) {
            double cost = vehicles[i].calculateRentalCost();
            total += cost;
            if (i > 0) line.append(" | ");
            line.append(vehicles[i].getClass().getSimpleName()).append(" ").append(Fmt.money(cost));
        }
        System.out.println(line);
        System.out.println("Combined total: " + Fmt.money(total));

        // Validation demo
        try {
            new Car("BAD-000", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected 0-day rental: " + e.getMessage());
        }
    }
}

/* =====================================================================
   PROGRAM 7: Bank Account Withdrawal Simulator
   ===================================================================== */
abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;   // accept only positive deposits
        balance += amount;
        return true;
    }

    // Deducts a valid amount (positive and not more than the balance).
    protected boolean debit(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    private static final double MINIMUM_BALANCE = 500;

    public SavingsAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() - amount < MINIMUM_BALANCE) return false;
        return debit(amount);
    }
}

class CheckingAccount extends BankAccount {
    private static final double FEE = 20;

    public CheckingAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() < amount + FEE) return false;
        return debit(amount + FEE);
    }
}

class BankDemo {
    public static void main(String[] args) {
        System.out.println("--- Program 7: Bank Account Withdrawal Simulator ---");
        BankAccount[] accounts = {
            new SavingsAccount("SA-001", 1000),
            new CheckingAccount("CA-001", 1000)
        };
        String[] labels = { "Savings", "Checking" };

        for (int i = 0; i < accounts.length; i++) {
            boolean first = accounts[i].withdraw(400);
            String firstText = Fmt.money(accounts[i].getBalance()) + " after the first attempt"
                    + (first ? "" : " (rejected)");
            boolean second = accounts[i].withdraw(200);
            String secondText = Fmt.money(accounts[i].getBalance()) + " after the second"
                    + (second ? "" : " (rejected)");
            System.out.println(labels[i] + ": " + firstText + " | " + secondText);
        }
    }
}

/* =====================================================================
   PROGRAM 8: Library Late Fee System
   ===================================================================== */
abstract class LibraryItem {
    private String itemId;
    private String title;
    private int daysOverdue;

    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        setDaysOverdue(daysOverdue);
    }

    public String getItemId() { return itemId; }
    public String getTitle() { return title; }
    public int getDaysOverdue() { return daysOverdue; }

    public void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0) {
            throw new IllegalArgumentException("Days overdue cannot be negative.");
        }
        this.daysOverdue = daysOverdue;
    }

    public abstract double calculateLateFee();
}

class Book extends LibraryItem {
    private static final double RATE_PER_DAY = 5;

    public Book(String itemId, String title, int daysOverdue) { super(itemId, title, daysOverdue); }

    @Override
    public double calculateLateFee() { return RATE_PER_DAY * getDaysOverdue(); }
}

class Magazine extends LibraryItem {
    private static final double RATE_PER_DAY = 3;
    private static final double MAX_FEE = 30;

    public Magazine(String itemId, String title, int daysOverdue) { super(itemId, title, daysOverdue); }

    @Override
    public double calculateLateFee() { return Math.min(RATE_PER_DAY * getDaysOverdue(), MAX_FEE); }
}

class DVD extends LibraryItem {
    private static final double RATE_PER_DAY = 10;

    public DVD(String itemId, String title, int daysOverdue) { super(itemId, title, daysOverdue); }

    @Override
    public double calculateLateFee() { return RATE_PER_DAY * getDaysOverdue(); }
}

class LibraryDemo {
    public static void main(String[] args) {
        System.out.println("--- Program 8: Library Late Fee System ---");
        ArrayList<LibraryItem> items = new ArrayList<>();
        items.add(new Book("B001", "Java Basics", 4));
        items.add(new Magazine("M001", "Tech Monthly", 12));
        items.add(new DVD("D001", "Intro to OOP", 0));

        double total = 0;
        int withFee = 0;
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            LibraryItem item = items.get(i);
            double fee = item.calculateLateFee();
            total += fee;
            if (fee > 0) withFee++;
            if (i > 0) line.append(" | ");
            line.append(item.getClass().getSimpleName()).append(" (")
                .append(item.getDaysOverdue()).append(" days): ").append(Fmt.money(fee));
        }
        System.out.println(line);
        System.out.println("Total: " + Fmt.money(total) + " across " + withFee + " items");
    }
}

/* =====================================================================
   PROGRAM 9: Online Store Checkout System
   ===================================================================== */
abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0) throw new IllegalArgumentException("Unit price cannot be negative.");
        if (quantity < 1) throw new IllegalArgumentException("Quantity must be at least one.");
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }

    public double getBaseSubtotal() { return unitPrice * quantity; }

    public abstract double calculateSubtotal();

    // Extra text shown after the price, e.g. ", 10% off"
    public String getPriceNote() { return ""; }
}

class RegularProduct extends Product {
    public RegularProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() { return getBaseSubtotal(); }
}

class DiscountedProduct extends Product {
    private double discountPercent;

    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
        super(name, unitPrice, quantity);
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100.");
        }
        this.discountPercent = discountPercent;
    }

    public double getDiscountPercent() { return discountPercent; }

    @Override
    public double calculateSubtotal() { return getBaseSubtotal() * (1 - discountPercent / 100.0); }

    @Override
    public String getPriceNote() { return ", " + Fmt.num(discountPercent) + "% off"; }
}

class BundleProduct extends Product {
    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        int groups = getQuantity() / 3;        // each complete group of 3
        int remaining = getQuantity() % 3;     // leftover units at full price
        return (groups * 2 + remaining) * getUnitPrice();
    }
}

class CheckoutDemo {
    public static void main(String[] args) {
        System.out.println("--- Program 9: Online Store Checkout System ---");
        ArrayList<Product> cart = new ArrayList<>();
        cart.add(new RegularProduct("Regular", 100, 2));
        cart.add(new DiscountedProduct("Discounted", 200, 3, 10));
        cart.add(new BundleProduct("Bundle", 50, 7));

        double grandTotal = 0;
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < cart.size(); i++) {
            Product p = cart.get(i);
            double sub = p.calculateSubtotal();
            grandTotal += sub;
            if (i > 0) line.append(" | ");
            line.append(p.getName()).append(" (").append(p.getQuantity()).append(" x PHP ")
                .append(Fmt.num(p.getUnitPrice())).append(p.getPriceNote()).append("): ")
                .append(Fmt.money(sub));
        }
        System.out.println(line);
        System.out.println("Grand total: " + Fmt.money(grandTotal));
    }
}

/* =====================================================================
   PROGRAM 10: Campus Utility Billing System
   ===================================================================== */
abstract class UtilityAccount {
    private String accountNumber;
    private String accountHolder;

    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }

    protected static double checkUsage(double usage) {
        if (usage < 0) throw new IllegalArgumentException("Usage cannot be negative.");
        return usage;
    }

    public abstract double calculateBill();

    public abstract String getUtilityName();

    public abstract String getUsageText();
}

class ElectricityAccount extends UtilityAccount {
    private double kWh;

    public ElectricityAccount(String accountNumber, String accountHolder, double kWh) {
        super(accountNumber, accountHolder);
        this.kWh = checkUsage(kWh);
    }

    @Override
    public double calculateBill() {
        if (kWh <= 100) return kWh * 10;
        return 100 * 10 + (kWh - 100) * 15;
    }

    @Override
    public String getUtilityName() { return "Electricity"; }

    @Override
    public String getUsageText() { return Fmt.num(kWh) + " kWh"; }
}

class WaterAccount extends UtilityAccount {
    private double cubicMeters;

    public WaterAccount(String accountNumber, String accountHolder, double cubicMeters) {
        super(accountNumber, accountHolder);
        this.cubicMeters = checkUsage(cubicMeters);
    }

    @Override
    public double calculateBill() {
        if (cubicMeters <= 10) return cubicMeters * 20;
        return 10 * 20 + (cubicMeters - 10) * 35;
    }

    @Override
    public String getUtilityName() { return "Water"; }

    @Override
    public String getUsageText() { return Fmt.num(cubicMeters) + " m³"; }
}

class InternetAccount extends UtilityAccount {
    private double gigabytes;

    public InternetAccount(String accountNumber, String accountHolder, double gigabytes) {
        super(accountNumber, accountHolder);
        this.gigabytes = checkUsage(gigabytes);
    }

    @Override
    public double calculateBill() {
        double extra = Math.max(0, gigabytes - 100);
        return 999 + extra * 10;
    }

    @Override
    public String getUtilityName() { return "Internet"; }

    @Override
    public String getUsageText() { return Fmt.num(gigabytes) + " GB"; }
}

class UtilityBillingDemo {
    public static void main(String[] args) {
        System.out.println("--- Program 10: Campus Utility Billing System ---");
        UtilityAccount[] accounts = {
            new ElectricityAccount("U001", "Campus Hall", 120),
            new WaterAccount("U002", "Campus Hall", 15),
            new InternetAccount("U003", "Campus Hall", 120)
        };

        UtilityAccount highest = accounts[0];
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < accounts.length; i++) {
            UtilityAccount a = accounts[i];
            if (a.calculateBill() > highest.calculateBill()) highest = a;
            if (i > 0) line.append(" | ");
            line.append(a.getUtilityName()).append(" (").append(a.getUsageText()).append("): ")
                .append(Fmt.money(a.calculateBill()));
        }
        System.out.println(line);
        System.out.println("Highest bill: " + highest.getUtilityName() + ", " + Fmt.money(highest.calculateBill()));
    }
}