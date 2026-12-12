package com.mycompany.week15_f_activity2_oop;

import java.util.ArrayList;e.
import java.util.Scanner;

public class Week15_f_activity2 {
    static int readNumber(Scanner input, String message, int min, int max) {
        while (true) {
            System.out.print(message);
            // try: run code that might throw an exception.
            try {
                // nextLine() reads the typed line; parseInt converts the text to a number.
                int value = Integer.parseInt(input.nextLine().trim());
                if (value >= min && value <= max) return value;
            // Not a number: ignore the error and ask again.
            } catch (NumberFormatException ignored) { }

            System.out.println("Invalid input. Enter a number from " + min + " to " + max + ".");
        }
    }

    // Asks for a decimal number from min to max and repeats until it is valid.
    static double readDecimal(Scanner input, String message, double min, double max) {
        // Keep asking until a valid value is returned.
        while (true) {
            System.out.print(message);
            // try: run code that might throw an exception.
            try {
                // nextLine() reads the typed line; parseDouble converts the text to a decimal.
                double value = Double.parseDouble(input.nextLine().trim());
                if (!Double.isNaN(value) && value >= min && value <= max) return value;
            // Not a number: ignore the error and ask again.
            } catch (NumberFormatException ignored) { }

            if (max == Double.MAX_VALUE) {
                System.out.println("Invalid input. Enter a number that is at least " + min + ".");
            } else {
                System.out.println("Invalid input. Enter a number from " + min + " to " + max + ".");
            }
        }
    }

    // Asks for text and repeats until it is not empty.
    static String readText(Scanner input, String message) {
        // Keep asking until a valid value is returned.
        while (true) {
            System.out.print(message);
            // nextLine() reads one line; trim() removes extra spaces.
            String value = input.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("Invalid input. This cannot be empty.");
        }
    }

    // ---------- Main menu ----------

    // main: the program's entry point.
    public static void main(String[] args) {
        // Create the Scanner that reads keyboard input (shared by all programs).
        Scanner input = new Scanner(System.in);
        int choice = -1;

        // Show the menu again until the user chooses 0 (Exit).
        while (choice != 0) {
            System.out.println("---- WEEK 15 - F-ACTIVITY 2 - OOP ----");
            System.out.println("[1] Animal Sound Simulator");
            System.out.println("[2] Area Calculator");
            System.out.println("[3] Employee Pay Calculator");
            System.out.println("[4] Delivery Fee Calculator");
            System.out.println("[5] Student Grade Calculator");
            System.out.println("[6] Vehicle Rental Billing System");
            System.out.println("[7] Bank Account Withdrawal Simulator");
            System.out.println("[8] Library Late Fee System");
            System.out.println("[9] Online Store Checkout System");
            System.out.println("[10] Campus Utility Billing System");
            System.out.println("[0] Exit");

            choice = readNumber(input, "Choice: ", 0, 10);

            System.out.println();

            // Run the program that matches the user's menu choice.
            if (choice == 1) {
                AnimalDemo.run(input);
            } else if (choice == 2) {
                ShapeDemo.run(input);
            } else if (choice == 3) {
                EmployeeDemo.run(input);
            } else if (choice == 4) {
                DeliveryDemo.run(input);
            } else if (choice == 5) {
                StudentDemo.run(input);
            } else if (choice == 6) {
                RentalDemo.run(input);
            } else if (choice == 7) {
                BankDemo.run(input);
            } else if (choice == 8) {
                LibraryDemo.run(input);
            } else if (choice == 9) {
                CheckoutDemo.run(input);
            } else if (choice == 10) {
                UtilityBillingDemo.run(input);
            } else {
                System.out.println("Thank you for using the program");
            }
            System.out.println();
        }
    }
}

// =====================================================================
// 1. Animal Sound Simulator
// =====================================================================

// Driver class: its main() runs this program.
class AnimalDemo {
    // main: starts this program by calling run() with a new Scanner.
    public static void main(String[] args) {
        run(new Scanner(System.in));
    }

    // run: does the work of this program, reading input from the shared Scanner.
    public static void run(Scanner input) {
        // try: run code that might throw an exception.
        try {
            int count = Week15_f_activity2.readNumber(input, "How many animals? (1-10): ", 1, 10);
            // Array of parent-class references: each slot can hold any child object.
            Animal[] animals = new Animal[count];

            for (int i = 1; i <= count; i++) {
                System.out.println("Animal " + i);
                int type = Week15_f_activity2.readNumber(input, "  Type [1] Dog [2] Cat: ", 1, 2);
                String name = Week15_f_activity2.readText(input, "  Name: ");
                if (type == 1) {
                    // Store a child object in a parent-type slot (upcasting).
                    animals[i - 1] = new Dog(name);
                } else {
                    animals[i - 1] = new Cat(name);
                }
            }

            System.out.println();
            // Polymorphism: the Animal reference runs the Dog or Cat version of makeSound().
            for (Animal animal : animals) {
                System.out.println(animal.getName() + ": " + animal.makeSound());
            }
        // catch: runs if invalid data threw an IllegalArgumentException; shows its message.
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// abstract class: cannot be created with 'new'; it is the common template for its children (abstraction).
abstract class Animal {
    // private fields: hidden from other classes (encapsulation).
    private String name;

    // Constructor: runs on 'new' to set the starting values.
    public Animal(String name) {
        // Calls the validated setter so invalid values are rejected.
        setName(name);
    }

    // Getter: lets other classes read the private field.
    public String getName() {
        return name;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    // abstract method: no body here; every child class must write its own version.
    public abstract String makeSound();
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class Dog extends Animal {
    // Constructor: runs on 'new' to set the starting values.
    public Dog(String name) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(name);
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public String makeSound() {
        return "Bark";
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class Cat extends Animal {
    // Constructor: runs on 'new' to set the starting values.
    public Cat(String name) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(name);
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public String makeSound() {
        return "Meow";
    }
}

// =====================================================================
// 2. Area Calculator
// =====================================================================

// Driver class: its main() runs this program.
class ShapeDemo {
    // main: starts this program by calling run() with a new Scanner.
    public static void main(String[] args) {
        run(new Scanner(System.in));
    }

    // run: does the work of this program, reading input from the shared Scanner.
    public static void run(Scanner input) {
        // try: run code that might throw an exception.
        try {
            int count = Week15_f_activity2.readNumber(input, "How many shapes? (1-10): ", 1, 10);
            // Array of parent-class references: each slot can hold any child object.
            Shape[] shapes = new Shape[count];

            for (int i = 1; i <= count; i++) {
                System.out.println("Shape " + i);
                int type = Week15_f_activity2.readNumber(input, "  Type [1] Rectangle [2] Circle: ", 1, 2);
                if (type == 1) {
                    int length = Week15_f_activity2.readNumber(input, "  Length: ", 1, Integer.MAX_VALUE);
                    int width = Week15_f_activity2.readNumber(input, "  Width: ", 1, Integer.MAX_VALUE);
                    // Store a child object in a parent-type slot (upcasting).
                    shapes[i - 1] = new Rectangle(length, width);
                } else {
                    int radius = Week15_f_activity2.readNumber(input, "  Radius: ", 1, Integer.MAX_VALUE);
                    shapes[i - 1] = new Circle(radius);
                }
            }

            System.out.println();
            // Polymorphism: the Shape reference runs the Rectangle or Circle version of calculateArea().
            for (Shape shape : shapes) {
                System.out.println(shape.toString() + ": " + String.format("%.2f", shape.calculateArea()));
            }
        // catch: runs if invalid data threw an IllegalArgumentException; shows its message.
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// abstract class: cannot be created with 'new'; it is the common template for its children (abstraction).
abstract class Shape {
    // private fields: hidden from other classes (encapsulation).
    private String name;

    // Constructor: runs on 'new' to set the starting values.
    public Shape(String name) {
        // Calls the validated setter so invalid values are rejected.
        setName(name);
    }

    // Getter: lets other classes read the private field.
    public String getName() {
        return name;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    // abstract method: no body here; every child class must write its own version.
    public abstract double calculateArea();
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class Rectangle extends Shape {
    // private fields: hidden from other classes (encapsulation).
    private int length;
    private int width;

    // Constructor: runs on 'new' to set the starting values.
    public Rectangle(int length, int width) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super("Rectangle");
        // Calls the validated setter so invalid values are rejected.
        setLength(length);
        // Calls the validated setter so invalid values are rejected.
        setWidth(width);
    }

    // Getter: lets other classes read the private field.
    public int getLength() {
        return length;
    }

    // Getter: lets other classes read the private field.
    public int getWidth() {
        return width;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setLength(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be greater than 0.");
        }
        this.length = length;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setWidth(int width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be greater than 0.");
        }
        this.width = width;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateArea() {
        // (double): cast, so the result is a decimal and cannot overflow as an int.
        return (double) length * width;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    // toString: the text used when the object is printed or joined to a String.
    public String toString() {
        return getName() + " (" + length + " \u00D7 " + width + ")";
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class Circle extends Shape {
    // private fields: hidden from other classes (encapsulation).
    private int radius;

    // Constructor: runs on 'new' to set the starting values.
    public Circle(int radius) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super("Circle");
        // Calls the validated setter so invalid values are rejected.
        setRadius(radius);
    }

    // Getter: lets other classes read the private field.
    public int getRadius() {
        return radius;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setRadius(int radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be greater than 0.");
        }
        this.radius = radius;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    // toString: the text used when the object is printed or joined to a String.
    public String toString() {
        return getName() + " (radius " + radius + ")";
    }
}

// =====================================================================
// 3. Employee Pay Calculator
// =====================================================================

// Driver class: its main() runs this program.
class EmployeeDemo {
    // main: starts this program by calling run() with a new Scanner.
    public static void main(String[] args) {
        run(new Scanner(System.in));
    }

    // run: does the work of this program, reading input from the shared Scanner.
    public static void run(Scanner input) {
        // try: run code that might throw an exception.
        try {
            int count = Week15_f_activity2.readNumber(input, "How many employees? (1-10): ", 1, 10);
            // Array of parent-class references: each slot can hold any child object.
            Employee[] employees = new Employee[count];

            for (int i = 1; i <= count; i++) {
                System.out.println("Employee " + i);
                int type = Week15_f_activity2.readNumber(input, "  Type [1] Salaried [2] Hourly: ", 1, 2);
                String id = Week15_f_activity2.readText(input, "  Employee ID: ");
                String name = Week15_f_activity2.readText(input, "  Name: ");
                if (type == 1) {
                    double fixedPay = Week15_f_activity2.readDecimal(input, "  Fixed pay (PHP): ", 0, Double.MAX_VALUE);
                    // Store a child object in a parent-type slot (upcasting).
                    employees[i - 1] = new SalariedEmployee(id, name, fixedPay);
                } else {
                    int hours = Week15_f_activity2.readNumber(input, "  Hours worked: ", 0, Integer.MAX_VALUE);
                    int rate = Week15_f_activity2.readNumber(input, "  Hourly rate (PHP): ", 0, Integer.MAX_VALUE);
                    employees[i - 1] = new HourlyEmployee(id, name, hours, rate);
                }
            }

            System.out.println();
            // Polymorphism: the Employee reference runs the correct calculatePay() for each child.
            for (Employee employee : employees) {
                System.out.println(employee.getEmployeeId() + " | " + employee.getName() + " | PHP "
                        + String.format("%,.2f", employee.calculatePay()) + employee.getPayDetails());
            }
        // catch: runs if invalid data threw an IllegalArgumentException; shows its message.
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// abstract class: cannot be created with 'new'; it is the common template for its children (abstraction).
abstract class Employee {
    // private fields: hidden from other classes (encapsulation).
    private String employeeId;
    private String name;

    // Constructor: runs on 'new' to set the starting values.
    public Employee(String employeeId, String name) {
        // Calls the validated setter so invalid values are rejected.
        setEmployeeId(employeeId);
        // Calls the validated setter so invalid values are rejected.
        setName(name);
    }

    // Getter: lets other classes read the private field.
    public String getEmployeeId() {
        return employeeId;
    }

    // Getter: lets other classes read the private field.
    public String getName() {
        return name;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setEmployeeId(String employeeId) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID cannot be empty.");
        }
        this.employeeId = employeeId.trim();
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    // abstract method: no body here; every child class must write its own version.
    public abstract double calculatePay();

    // Normal method with a default (empty) result; children may override it.
    public String getPayDetails() {
        return "";
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class SalariedEmployee extends Employee {
    // private fields: hidden from other classes (encapsulation).
    private double fixedPay;

    // Constructor: runs on 'new' to set the starting values.
    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(employeeId, name);
        // Calls the validated setter so invalid values are rejected.
        setFixedPay(fixedPay);
    }

    // Getter: lets other classes read the private field.
    public double getFixedPay() {
        return fixedPay;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setFixedPay(double fixedPay) {
        if (fixedPay < 0) {
            throw new IllegalArgumentException("Fixed pay cannot be negative.");
        }
        this.fixedPay = fixedPay;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculatePay() {
        return fixedPay;
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class HourlyEmployee extends Employee {
    // private fields: hidden from other classes (encapsulation).
    private int hoursWorked;
    private int hourlyRate;

    // Constructor: runs on 'new' to set the starting values.
    public HourlyEmployee(String employeeId, String name, int hoursWorked, int hourlyRate) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(employeeId, name);
        // Calls the validated setter so invalid values are rejected.
        setHoursWorked(hoursWorked);
        // Calls the validated setter so invalid values are rejected.
        setHourlyRate(hourlyRate);
    }

    // Getter: lets other classes read the private field.
    public int getHoursWorked() {
        return hoursWorked;
    }

    // Getter: lets other classes read the private field.
    public int getHourlyRate() {
        return hourlyRate;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setHoursWorked(int hoursWorked) {
        if (hoursWorked < 0) {
            throw new IllegalArgumentException("Hours worked cannot be negative.");
        }
        this.hoursWorked = hoursWorked;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setHourlyRate(int hourlyRate) {
        if (hourlyRate < 0) {
            throw new IllegalArgumentException("Hourly rate cannot be negative.");
        }
        this.hourlyRate = hourlyRate;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculatePay() {
        // (double): cast, so the result is a decimal and cannot overflow as an int.
        return (double) hoursWorked * hourlyRate;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    // Normal method with a default (empty) result; children may override it.
    public String getPayDetails() {
        return " (" + hoursWorked + " hours at PHP " + hourlyRate + " per hour)";
    }
}

// =====================================================================
// 4. Delivery Fee Calculator
// =====================================================================

// Driver class: its main() runs this program.
class DeliveryDemo {
    // main: starts this program by calling run() with a new Scanner.
    public static void main(String[] args) {
        run(new Scanner(System.in));
    }

    // run: does the work of this program, reading input from the shared Scanner.
    public static void run(Scanner input) {
        // try: run code that might throw an exception.
        try {
            int count = Week15_f_activity2.readNumber(input, "How many deliveries? (1-10): ", 1, 10);
            // Array of parent-class references: each slot can hold any child object.
            Delivery[] deliveries = new Delivery[count];

            for (int i = 1; i <= count; i++) {
                System.out.println("Delivery " + i);
                int type = Week15_f_activity2.readNumber(input, "  Type [1] Standard [2] Express: ", 1, 2);
                String tracking = Week15_f_activity2.readText(input, "  Tracking number: ");
                int baseFee = Week15_f_activity2.readNumber(input, "  Base fee (PHP): ", 0, Integer.MAX_VALUE);
                if (type == 1) {
                    // Store a child object in a parent-type slot (upcasting).
                    deliveries[i - 1] = new StandardDelivery(tracking, baseFee);
                } else {
                    int surcharge = Week15_f_activity2.readNumber(input, "  Express surcharge (PHP): ", 0, Integer.MAX_VALUE);
                    deliveries[i - 1] = new ExpressDelivery(tracking, baseFee, surcharge);
                }
            }

            System.out.println();
            // Polymorphism: the Delivery reference runs the correct calculateFee() for each child.
            for (Delivery delivery : deliveries) {
                System.out.println(delivery.getTrackingNumber() + " | " + delivery.getType() + " | PHP "
                        + String.format("%,.2f", delivery.calculateFee()) + delivery.getFeeDetails());
            }
        // catch: runs if invalid data threw an IllegalArgumentException; shows its message.
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// abstract class: cannot be created with 'new'; it is the common template for its children (abstraction).
abstract class Delivery {
    // private fields: hidden from other classes (encapsulation).
    private String trackingNumber;

    // Constructor: runs on 'new' to set the starting values.
    public Delivery(String trackingNumber) {
        // Calls the validated setter so invalid values are rejected.
        setTrackingNumber(trackingNumber);
    }

    // Getter: lets other classes read the private field.
    public String getTrackingNumber() {
        return trackingNumber;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setTrackingNumber(String trackingNumber) {
        if (trackingNumber == null || trackingNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Tracking number cannot be empty.");
        }
        this.trackingNumber = trackingNumber.trim();
    }

    // abstract method: no body here; every child class must write its own version.
    public abstract double calculateFee();

    // abstract method: no body here; every child class must write its own version.
    public abstract String getType();

    // Normal method with a default (empty) result; children may override it.
    public String getFeeDetails() {
        return "";
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class StandardDelivery extends Delivery {
    // private fields: hidden from other classes (encapsulation).
    private int baseFee;

    // Constructor: runs on 'new' to set the starting values.
    public StandardDelivery(String trackingNumber, int baseFee) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(trackingNumber);
        // Calls the validated setter so invalid values are rejected.
        setBaseFee(baseFee);
    }

    // Getter: lets other classes read the private field.
    public int getBaseFee() {
        return baseFee;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setBaseFee(int baseFee) {
        if (baseFee < 0) {
            throw new IllegalArgumentException("Base fee cannot be negative.");
        }
        this.baseFee = baseFee;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateFee() {
        return baseFee;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public String getType() {
        return "Standard";
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class ExpressDelivery extends Delivery {
    // private fields: hidden from other classes (encapsulation).
    private int baseFee;
    private int expressSurcharge;

    // Constructor: runs on 'new' to set the starting values.
    public ExpressDelivery(String trackingNumber, int baseFee, int expressSurcharge) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(trackingNumber);
        // Calls the validated setter so invalid values are rejected.
        setBaseFee(baseFee);
        // Calls the validated setter so invalid values are rejected.
        setExpressSurcharge(expressSurcharge);
    }

    // Getter: lets other classes read the private field.
    public int getBaseFee() {
        return baseFee;
    }

    // Getter: lets other classes read the private field.
    public int getExpressSurcharge() {
        return expressSurcharge;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setBaseFee(int baseFee) {
        if (baseFee < 0) {
            throw new IllegalArgumentException("Base fee cannot be negative.");
        }
        this.baseFee = baseFee;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setExpressSurcharge(int expressSurcharge) {
        if (expressSurcharge < 0) {
            throw new IllegalArgumentException("Express surcharge cannot be negative.");
        }
        this.expressSurcharge = expressSurcharge;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateFee() {
        return baseFee + expressSurcharge;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public String getType() {
        return "Express";
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    // Normal method with a default (empty) result; children may override it.
    public String getFeeDetails() {
        return " (PHP " + baseFee + " base fee plus PHP " + expressSurcharge + " surcharge)";
    }
}

// =====================================================================
// 5. Student Grade Calculator
// =====================================================================

// Driver class: its main() runs this program.
class StudentDemo {
    // main: starts this program by calling run() with a new Scanner.
    public static void main(String[] args) {
        run(new Scanner(System.in));
    }

    // run: does the work of this program, reading input from the shared Scanner.
    public static void run(Scanner input) {
        // try: run code that might throw an exception.
        try {
            int count = Week15_f_activity2.readNumber(input, "How many students? (1-10): ", 1, 10);
            // Array of parent-class references: each slot can hold any child object.
            Student[] students = new Student[count];

            for (int i = 1; i <= count; i++) {
                System.out.println("Student " + i);
                int type = Week15_f_activity2.readNumber(input, "  Type [1] Lecture [2] Lab: ", 1, 2);
                String id = Week15_f_activity2.readText(input, "  Student ID: ");
                String name = Week15_f_activity2.readText(input, "  Name: ");
                if (type == 1) {
                    int quiz = Week15_f_activity2.readNumber(input, "  Quiz score (0-100): ", 0, 100);
                    int exam = Week15_f_activity2.readNumber(input, "  Exam score (0-100): ", 0, 100);
                    // Store a child object in a parent-type slot (upcasting).
                    students[i - 1] = new LectureStudent(id, name, quiz, exam);
                } else {
                    int activity = Week15_f_activity2.readNumber(input, "  Activity score (0-100): ", 0, 100);
                    int practical = Week15_f_activity2.readNumber(input, "  Practical score (0-100): ", 0, 100);
                    students[i - 1] = new LabStudent(id, name, activity, practical);
                }
            }

            System.out.println();
            // Polymorphism: the Student reference runs the correct calculateGrade() for each child.
            for (Student student : students) {
                System.out.println(student.getStudentId() + " | " + student.getName() + " | "
                        + String.format("%.2f", student.calculateGrade()) + student.getGradeDetails());
            }
        // catch: runs if invalid data threw an IllegalArgumentException; shows its message.
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// abstract class: cannot be created with 'new'; it is the common template for its children (abstraction).
abstract class Student {
    // private fields: hidden from other classes (encapsulation).
    private String studentId;
    private String name;

    // Constructor: runs on 'new' to set the starting values.
    public Student(String studentId, String name) {
        // Calls the validated setter so invalid values are rejected.
        setStudentId(studentId);
        // Calls the validated setter so invalid values are rejected.
        setName(name);
    }

    // Getter: lets other classes read the private field.
    public String getStudentId() {
        return studentId;
    }

    // Getter: lets other classes read the private field.
    public String getName() {
        return name;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        this.studentId = studentId.trim();
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    // protected: usable only inside this class and its child classes.
    protected int checkScore(int score, String scoreName) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException(scoreName + " must be from 0 to 100.");
        }
        return score;
    }

    // abstract method: no body here; every child class must write its own version.
    public abstract double calculateGrade();

    // Normal method with a default (empty) result; children may override it.
    public String getGradeDetails() {
        return "";
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class LectureStudent extends Student {
    // static final: a constant shared by the class; its value can never change.
    private static final double QUIZ_WEIGHT = 0.40;
    private static final double EXAM_WEIGHT = 0.60;

    // private fields: hidden from other classes (encapsulation).
    private int quizScore;
    private int examScore;

    // Constructor: runs on 'new' to set the starting values.
    public LectureStudent(String studentId, String name, int quizScore, int examScore) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(studentId, name);
        // Calls the validated setter so invalid values are rejected.
        setQuizScore(quizScore);
        // Calls the validated setter so invalid values are rejected.
        setExamScore(examScore);
    }

    // Getter: lets other classes read the private field.
    public int getQuizScore() {
        return quizScore;
    }

    // Getter: lets other classes read the private field.
    public int getExamScore() {
        return examScore;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setQuizScore(int quizScore) {
        this.quizScore = checkScore(quizScore, "Quiz score");
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setExamScore(int examScore) {
        this.examScore = checkScore(examScore, "Exam score");
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateGrade() {
        return quizScore * QUIZ_WEIGHT + examScore * EXAM_WEIGHT;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    // Normal method with a default (empty) result; children may override it.
    public String getGradeDetails() {
        return " (quiz " + quizScore + ", exam " + examScore + ")";
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class LabStudent extends Student {
    // static final: a constant shared by the class; its value can never change.
    private static final double ACTIVITY_WEIGHT = 0.50;
    private static final double PRACTICAL_WEIGHT = 0.50;

    // private fields: hidden from other classes (encapsulation).
    private int activityScore;
    private int practicalScore;

    // Constructor: runs on 'new' to set the starting values.
    public LabStudent(String studentId, String name, int activityScore, int practicalScore) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(studentId, name);
        // Calls the validated setter so invalid values are rejected.
        setActivityScore(activityScore);
        // Calls the validated setter so invalid values are rejected.
        setPracticalScore(practicalScore);
    }

    // Getter: lets other classes read the private field.
    public int getActivityScore() {
        return activityScore;
    }

    // Getter: lets other classes read the private field.
    public int getPracticalScore() {
        return practicalScore;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setActivityScore(int activityScore) {
        this.activityScore = checkScore(activityScore, "Activity score");
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setPracticalScore(int practicalScore) {
        this.practicalScore = checkScore(practicalScore, "Practical score");
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateGrade() {
        return activityScore * ACTIVITY_WEIGHT + practicalScore * PRACTICAL_WEIGHT;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    // Normal method with a default (empty) result; children may override it.
    public String getGradeDetails() {
        return " (activity " + activityScore + ", practical " + practicalScore + ")";
    }
}

// =====================================================================
// 6. Vehicle Rental Billing System
// =====================================================================

// abstract class: cannot be created with 'new'; it is the common template for its children (abstraction).
abstract class RentalVehicle {
    // private fields: hidden from other classes (encapsulation).
    private String plateNumber;
    private int rentalDays;

    // Constructor: runs on 'new' to set the starting values.
    public RentalVehicle(String plateNumber, int rentalDays) {
        this.plateNumber = plateNumber;
        // Calls the validated setter so invalid values are rejected.
        setRentalDays(rentalDays);
    }

    // Getter: lets other classes read the private field.
    public String getPlateNumber() {
        return plateNumber;
    }

    // Getter: lets other classes read the private field.
    public int getRentalDays() {
        return rentalDays;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setRentalDays(int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental period must be at least one day.");
        }
        this.rentalDays = rentalDays;
    }

    // abstract method: no body here; every child class must write its own version.
    public abstract double calculateRentalCost();
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class Car extends RentalVehicle {
    // private fields: hidden from other classes (encapsulation).
    private double dailyRate = 1500;

    // Constructor: runs on 'new' to set the starting values.
    public Car(String plateNumber, int rentalDays) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(plateNumber, rentalDays);
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateRentalCost() {
        return getRentalDays() * dailyRate;
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class Motorcycle extends RentalVehicle {
    // private fields: hidden from other classes (encapsulation).
    private double dailyRate = 600;
    private double discountRate = 0.10;
    private int discountMinimumDays = 3;

    // Constructor: runs on 'new' to set the starting values.
    public Motorcycle(String plateNumber, int rentalDays) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(plateNumber, rentalDays);
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateRentalCost() {
        double cost = getRentalDays() * dailyRate;
        if (getRentalDays() >= discountMinimumDays) {
            cost = cost - cost * discountRate;
        }
        return cost;
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class Van extends RentalVehicle {
    // private fields: hidden from other classes (encapsulation).
    private double dailyRate = 2000;
    private double cleaningFee = 500;

    // Constructor: runs on 'new' to set the starting values.
    public Van(String plateNumber, int rentalDays) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(plateNumber, rentalDays);
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateRentalCost() {
        return getRentalDays() * dailyRate + cleaningFee;
    }
}

// Driver class: its main() runs this program.
class RentalDemo {
    // static: a helper called without creating an object. Formats a number as money.
    static String money(double amount) {
        // %,.2f = thousands commas and 2 decimal places (e.g., 1,500.00).
        return String.format("%,.2f", amount);
    }

    // main: starts this program by calling run() with a new Scanner.
    public static void main(String[] args) {
        run(new Scanner(System.in));
    }

    // run: does the work of this program, reading input from the shared Scanner.
    public static void run(Scanner input) {
        // try: run code that might throw an exception.
        try {
            int count = Week15_f_activity2.readNumber(input, "How many vehicles? (1-10): ", 1, 10);
            // Array of parent-class references: each slot can hold any child object.
            RentalVehicle[] vehicles = new RentalVehicle[count];

            for (int i = 1; i <= count; i++) {
                System.out.println("Vehicle " + i);
                int type = Week15_f_activity2.readNumber(input, "  Type [1] Car [2] Motorcycle [3] Van: ", 1, 3);
                String plate = Week15_f_activity2.readText(input, "  Plate number: ");
                int days = Week15_f_activity2.readNumber(input, "  Rental days: ", 1, Integer.MAX_VALUE);
                if (type == 1) {
                    // Store a child object in a parent-type slot (upcasting).
                    vehicles[i - 1] = new Car(plate, days);
                } else if (type == 2) {
                    vehicles[i - 1] = new Motorcycle(plate, days);
                } else {
                    vehicles[i - 1] = new Van(plate, days);
                }
            }

            System.out.println();
            double total = 0;
            for (int i = 0; i < vehicles.length; i++) {
                // Polymorphism: calls Car, Motorcycle, or Van's own calculateRentalCost().
                double cost = vehicles[i].calculateRentalCost();
                total += cost;
                // getSimpleName(): gets the actual child class name (e.g., Car) at runtime.
                System.out.print(vehicles[i].getClass().getSimpleName() + " PHP " + money(cost));
                if (i < vehicles.length - 1) {
                    System.out.print(" | ");
                } else {
                    System.out.println();
                }
            }
            System.out.println("Combined total: PHP " + money(total));
        // catch: runs if invalid data threw an IllegalArgumentException; shows its message.
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// =====================================================================
// 7. Bank Account Withdrawal Simulator
// =====================================================================

// abstract class: cannot be created with 'new'; it is the common template for its children (abstraction).
abstract class BankAccount {
    // private fields: hidden from other classes (encapsulation).
    private String accountNumber;
    private double balance;

    // Constructor: runs on 'new' to set the starting values.
    public BankAccount(String accountNumber, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getter: lets other classes read the private field.
    public String getAccountNumber() {
        return accountNumber;
    }

    // Getter: lets other classes read the private field.
    public double getBalance() {
        return balance;
    }

    // deposit: adds money only when the amount is positive.
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be a positive amount.");
        }
        balance += amount;
    }

    // protected: usable only inside this class and its child classes.
    protected void debit(double amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid amount to deduct.");
        }
        balance -= amount;
    }

    // abstract method: no body here; every child class must write its own version.
    public abstract boolean withdraw(double amount);
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class SavingsAccount extends BankAccount {
    // private fields: hidden from other classes (encapsulation).
    private double minimumBalance = 500;

    // Constructor: runs on 'new' to set the starting values.
    public SavingsAccount(String accountNumber, double balance) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(accountNumber, balance);
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() - amount < minimumBalance) {
            return false;
        }
        debit(amount);
        return true;
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class CheckingAccount extends BankAccount {
    // private fields: hidden from other classes (encapsulation).
    private double withdrawalFee = 20;

    // Constructor: runs on 'new' to set the starting values.
    public CheckingAccount(String accountNumber, double balance) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(accountNumber, balance);
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public boolean withdraw(double amount) {
        double totalCharge = amount + withdrawalFee;
        if (amount <= 0 || getBalance() < totalCharge) {
            return false;
        }
        debit(totalCharge);
        return true;
    }
}

// Driver class: its main() runs this program.
class BankDemo {
    // static: a helper called without creating an object. Formats a number as money.
    static String money(double amount) {
        // %,.2f = thousands commas and 2 decimal places (e.g., 1,500.00).
        return String.format("%,.2f", amount);
    }

    // main: starts this program by calling run() with a new Scanner.
    public static void main(String[] args) {
        run(new Scanner(System.in));
    }

    // run: does the work of this program, reading input from the shared Scanner.
    public static void run(Scanner input) {
        // try: run code that might throw an exception.
        try {
            String savingsNumber = Week15_f_activity2.readText(input, "Savings account number: ");
            String checkingNumber = Week15_f_activity2.readText(input, "Checking account number: ");
            double opening = Week15_f_activity2.readDecimal(input, "Opening balance for both accounts (PHP): ", 0, Double.MAX_VALUE);
            double firstAmount = Week15_f_activity2.readDecimal(input, "First withdrawal amount (PHP): ", 0, Double.MAX_VALUE);
            double secondAmount = Week15_f_activity2.readDecimal(input, "Second withdrawal amount (PHP): ", 0, Double.MAX_VALUE);

            // Array of parent-class references: each slot can hold any child object.
            BankAccount[] accounts = {
                new SavingsAccount(savingsNumber, opening),
                new CheckingAccount(checkingNumber, opening)
            };

            System.out.println();
            for (int i = 0; i < accounts.length; i++) {
                // Polymorphism: calls the Savings or Checking version of withdraw().
                boolean firstAccepted = accounts[i].withdraw(firstAmount);
                double afterFirst = accounts[i].getBalance();
                boolean secondAccepted = accounts[i].withdraw(secondAmount);
                double afterSecond = accounts[i].getBalance();

                // getSimpleName(): gets the actual child class name (e.g., Car) at runtime.
                String name = accounts[i].getClass().getSimpleName().replace("Account", "");
                // Ternary: condition ? valueIfTrue : valueIfFalse.
                String firstNote = firstAccepted ? "" : " (rejected)";
                // Ternary: condition ? valueIfTrue : valueIfFalse.
                String secondNote = secondAccepted ? "" : " (rejected)";

                System.out.println(name + ": PHP " + money(afterFirst) + " after the first attempt" + firstNote
                        + " | PHP " + money(afterSecond) + " after the second" + secondNote);
            }
        // catch: runs if invalid data threw an IllegalArgumentException; shows its message.
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// =====================================================================
// 8. Library Late Fee System
// =====================================================================

// abstract class: cannot be created with 'new'; it is the common template for its children (abstraction).
abstract class LibraryItem {
    // private fields: hidden from other classes (encapsulation).
    private String itemId;
    private String title;
    private int daysOverdue;

    // Constructor: runs on 'new' to set the starting values.
    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        // Calls the validated setter so invalid values are rejected.
        setDaysOverdue(daysOverdue);
    }

    // Getter: lets other classes read the private field.
    public String getItemId() {
        return itemId;
    }

    // Getter: lets other classes read the private field.
    public String getTitle() {
        return title;
    }

    // Getter: lets other classes read the private field.
    public int getDaysOverdue() {
        return daysOverdue;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0) {
            throw new IllegalArgumentException("Days overdue cannot be negative.");
        }
        this.daysOverdue = daysOverdue;
    }

    // abstract method: no body here; every child class must write its own version.
    public abstract double calculateLateFee();

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    // toString: the text used when the object is printed or joined to a String.
    public String toString() {
        // Ternary: condition ? valueIfTrue : valueIfFalse.
        String dayWord = daysOverdue == 1 ? " day" : " days";
        // getSimpleName(): gets the actual child class name (e.g., Car) at runtime.
        return getClass().getSimpleName() + " (" + daysOverdue + dayWord + ")";
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class Book extends LibraryItem {
    // private fields: hidden from other classes (encapsulation).
    private double feePerDay = 5;

    // Constructor: runs on 'new' to set the starting values.
    public Book(String itemId, String title, int daysOverdue) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(itemId, title, daysOverdue);
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * feePerDay;
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class Magazine extends LibraryItem {
    // private fields: hidden from other classes (encapsulation).
    private double feePerDay = 3;
    private double maximumFee = 30;

    // Constructor: runs on 'new' to set the starting values.
    public Magazine(String itemId, String title, int daysOverdue) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(itemId, title, daysOverdue);
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateLateFee() {
        double fee = getDaysOverdue() * feePerDay;
        if (fee > maximumFee) {
            fee = maximumFee;
        }
        return fee;
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class DVD extends LibraryItem {
    // private fields: hidden from other classes (encapsulation).
    private double feePerDay = 10;

    // Constructor: runs on 'new' to set the starting values.
    public DVD(String itemId, String title, int daysOverdue) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(itemId, title, daysOverdue);
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * feePerDay;
    }
}

// Driver class: its main() runs this program.
class LibraryDemo {
    // static: a helper called without creating an object. Formats a number as money.
    static String money(double amount) {
        // %,.2f = thousands commas and 2 decimal places (e.g., 1,500.00).
        return String.format("%,.2f", amount);
    }

    // main: starts this program by calling run() with a new Scanner.
    public static void main(String[] args) {
        run(new Scanner(System.in));
    }

    // run: does the work of this program, reading input from the shared Scanner.
    public static void run(Scanner input) {
        // try: run code that might throw an exception.
        try {
            int count = Week15_f_activity2.readNumber(input, "How many borrowed items? (1-10): ", 1, 10);
            // ArrayList of the parent type: a resizable list that can hold any child object.
            ArrayList<LibraryItem> items = new ArrayList<LibraryItem>();

            for (int i = 1; i <= count; i++) {
                System.out.println("Item " + i);
                int type = Week15_f_activity2.readNumber(input, "  Type [1] Book [2] Magazine [3] DVD: ", 1, 3);
                String id = Week15_f_activity2.readText(input, "  Item ID: ");
                String title = Week15_f_activity2.readText(input, "  Title: ");
                int days = Week15_f_activity2.readNumber(input, "  Days overdue: ", 0, Integer.MAX_VALUE);
                if (type == 1) {
                    // Store a child object in a parent-type slot (upcasting).
                    items.add(new Book(id, title, days));
                } else if (type == 2) {
                    items.add(new Magazine(id, title, days));
                } else {
                    items.add(new DVD(id, title, days));
                }
            }

            System.out.println();

            String[] entries = new String[items.size() + 1];
            double totalFees = 0;
            int itemsWithFee = 0;

            for (int i = 0; i < items.size(); i++) {
                // Polymorphism: calls Book, Magazine, or DVD's own calculateLateFee().
                double fee = items.get(i).calculateLateFee();
                totalFees += fee;
                if (fee > 0) {
                    itemsWithFee++;
                }
                entries[i] = items.get(i) + ": PHP " + money(fee);
            }

            // Ternary: condition ? valueIfTrue : valueIfFalse.
            String itemWord = itemsWithFee == 1 ? " item" : " items";
            entries[items.size()] = "Total: PHP " + money(totalFees) + " across " + itemsWithFee + itemWord;

            for (int i = 0; i < items.size(); i++) {
                System.out.print(entries[i]);
                if (i < items.size() - 1) {
                    System.out.print(" | ");
                } else {
                    System.out.println();
                }
            }
            System.out.println(entries[items.size()]);
        // catch: runs if invalid data threw an IllegalArgumentException; shows its message.
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// =====================================================================
// 9. Online Store Checkout System
// =====================================================================

// abstract class: cannot be created with 'new'; it is the common template for its children (abstraction).
abstract class Product {
    // private fields: hidden from other classes (encapsulation).
    private String name;
    private double unitPrice;
    private int quantity;

    // Constructor: runs on 'new' to set the starting values.
    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least one.");
        }
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    // Getter: lets other classes read the private field.
    public String getName() {
        return name;
    }

    // Getter: lets other classes read the private field.
    public double getUnitPrice() {
        return unitPrice;
    }

    // Getter: lets other classes read the private field.
    public int getQuantity() {
        return quantity;
    }

    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }

    // protected static: shared helper usable only inside this class and its children.
    protected static String plain(double value) {
        // Whole number? Print it without decimals (100, not 100.00).
        if (value == Math.floor(value)) {
            return String.valueOf((int) value);
        }
        return String.format("%.2f", value);
    }

    // abstract method: no body here; every child class must write its own version.
    public abstract double calculateSubtotal();

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    // toString: the text used when the object is printed or joined to a String.
    public String toString() {
        return name + " (" + quantity + " \u00D7 PHP " + plain(unitPrice) + ")";
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class RegularProduct extends Product {
    // Constructor: runs on 'new' to set the starting values.
    public RegularProduct(String name, double unitPrice, int quantity) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(name, unitPrice, quantity);
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class DiscountedProduct extends Product {
    // private fields: hidden from other classes (encapsulation).
    private double discountPercent;

    // Constructor: runs on 'new' to set the starting values.
    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(name, unitPrice, quantity);
        // Calls the validated setter so invalid values are rejected.
        setDiscountPercent(discountPercent);
    }

    // Getter: lets other classes read the private field.
    public double getDiscountPercent() {
        return discountPercent;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setDiscountPercent(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount must be from 0 to 100 percent.");
        }
        this.discountPercent = discountPercent;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateSubtotal() {
        double discountAmount = getBaseSubtotal() * discountPercent / 100;
        return getBaseSubtotal() - discountAmount;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    // toString: the text used when the object is printed or joined to a String.
    public String toString() {
        return getName() + " (" + getQuantity() + " \u00D7 PHP " + plain(getUnitPrice()) + ", " + plain(discountPercent) + "% off)";
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class BundleProduct extends Product {
    // Constructor: runs on 'new' to set the starting values.
    public BundleProduct(String name, double unitPrice, int quantity) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(name, unitPrice, quantity);
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateSubtotal() {
        int completeGroups = getQuantity() / 3;
        int remainingUnits = getQuantity() % 3;
        int chargedUnits = completeGroups * 2 + remainingUnits;
        return chargedUnits * getUnitPrice();
    }
}

// Driver class: its main() runs this program.
class CheckoutDemo {
    // static: a helper called without creating an object. Formats a number as money.
    static String money(double amount) {
        // %,.2f = thousands commas and 2 decimal places (e.g., 1,500.00).
        return String.format("%,.2f", amount);
    }

    // static helper: prints the entries two per line, separated by ' | '.
    static void printEntries(String[] entries) {
        for (int i = 0; i < entries.length; i++) {
            System.out.print(entries[i]);
            // New line after every second entry and after the last one.
            if (i % 2 == 1 || i == entries.length - 1) {
                System.out.println();
            } else {
                System.out.print(" | ");
            }
        }
    }

    // main: starts this program by calling run() with a new Scanner.
    public static void main(String[] args) {
        run(new Scanner(System.in));
    }

    // run: does the work of this program, reading input from the shared Scanner.
    public static void run(Scanner input) {
        // try: run code that might throw an exception.
        try {
            int count = Week15_f_activity2.readNumber(input, "How many products in the cart? (1-10): ", 1, 10);
            // ArrayList of the parent type: a resizable list that can hold any child object.
            ArrayList<Product> cart = new ArrayList<Product>();

            for (int i = 1; i <= count; i++) {
                System.out.println("Product " + i);
                int type = Week15_f_activity2.readNumber(input, "  Type [1] Regular [2] Discounted [3] Bundle (buy 2 get 1 free): ", 1, 3);
                String name = Week15_f_activity2.readText(input, "  Name: ");
                double price = Week15_f_activity2.readDecimal(input, "  Unit price (PHP): ", 0, Double.MAX_VALUE);
                int quantity = Week15_f_activity2.readNumber(input, "  Quantity: ", 1, Integer.MAX_VALUE);
                if (type == 1) {
                    // Store a child object in a parent-type slot (upcasting).
                    cart.add(new RegularProduct(name, price, quantity));
                } else if (type == 2) {
                    double discount = Week15_f_activity2.readDecimal(input, "  Discount percent (0-100): ", 0, 100);
                    cart.add(new DiscountedProduct(name, price, quantity, discount));
                } else {
                    cart.add(new BundleProduct(name, price, quantity));
                }
            }

            System.out.println();

            String[] entries = new String[cart.size() + 1];
            double grandTotal = 0;

            for (int i = 0; i < cart.size(); i++) {
                // Polymorphism: calls the correct calculateSubtotal() for each product type.
                double subtotal = cart.get(i).calculateSubtotal();
                grandTotal += subtotal;
                entries[i] = cart.get(i) + ": PHP " + money(subtotal);
            }
            entries[cart.size()] = "Grand total: PHP " + money(grandTotal);

            printEntries(entries);
        // catch: runs if invalid data threw an IllegalArgumentException; shows its message.
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// =====================================================================
// 10. Campus Utility Billing System
// =====================================================================

// abstract class: cannot be created with 'new'; it is the common template for its children (abstraction).
abstract class UtilityAccount {
    // private fields: hidden from other classes (encapsulation).
    private String accountNumber;
    private String accountHolder;

    // Constructor: runs on 'new' to set the starting values.
    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }

    // Getter: lets other classes read the private field.
    public String getAccountNumber() {
        return accountNumber;
    }

    // Getter: lets other classes read the private field.
    public String getAccountHolder() {
        return accountHolder;
    }

    // protected static: shared helper usable only inside this class and its children.
    protected static String plain(double value) {
        // Whole number? Print it without decimals (100, not 100.00).
        if (value == Math.floor(value)) {
            return String.valueOf((int) value);
        }
        return String.format("%.2f", value);
    }

    // abstract method: no body here; every child class must write its own version.
    public abstract double calculateBill();
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class ElectricityAccount extends UtilityAccount {
    // private fields: hidden from other classes (encapsulation).
    private double usage;
    private double firstBlockKwh = 100;
    private double firstBlockRate = 10;
    private double extraRate = 15;

    // Constructor: runs on 'new' to set the starting values.
    public ElectricityAccount(String accountNumber, String accountHolder, double usage) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(accountNumber, accountHolder);
        // Calls the validated setter so invalid values are rejected.
        setUsage(usage);
    }

    // Getter: lets other classes read the private field.
    public double getUsage() {
        return usage;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setUsage(double usage) {
        if (usage < 0) {
            throw new IllegalArgumentException("Electricity usage cannot be negative.");
        }
        this.usage = usage;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateBill() {
        if (usage <= firstBlockKwh) {
            return usage * firstBlockRate;
        }
        return firstBlockKwh * firstBlockRate + (usage - firstBlockKwh) * extraRate;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    // toString: the text used when the object is printed or joined to a String.
    public String toString() {
        return "Electricity (" + plain(usage) + " kWh)";
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class WaterAccount extends UtilityAccount {
    // private fields: hidden from other classes (encapsulation).
    private double usage;
    private double firstBlockCubicMeters = 10;
    private double firstBlockRate = 20;
    private double extraRate = 35;

    // Constructor: runs on 'new' to set the starting values.
    public WaterAccount(String accountNumber, String accountHolder, double usage) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(accountNumber, accountHolder);
        // Calls the validated setter so invalid values are rejected.
        setUsage(usage);
    }

    // Getter: lets other classes read the private field.
    public double getUsage() {
        return usage;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setUsage(double usage) {
        if (usage < 0) {
            throw new IllegalArgumentException("Water usage cannot be negative.");
        }
        this.usage = usage;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateBill() {
        if (usage <= firstBlockCubicMeters) {
            return usage * firstBlockRate;
        }
        return firstBlockCubicMeters * firstBlockRate + (usage - firstBlockCubicMeters) * extraRate;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    // toString: the text used when the object is printed or joined to a String.
    public String toString() {
        return "Water (" + plain(usage) + " m\u00B3)";
    }
}

// extends: this child class inherits the fields and methods of its parent (inheritance).
class InternetAccount extends UtilityAccount {
    // private fields: hidden from other classes (encapsulation).
    private double usage;
    private double basePrice = 999;
    private double includedGb = 100;
    private double extraRate = 10;

    // Constructor: runs on 'new' to set the starting values.
    public InternetAccount(String accountNumber, String accountHolder, double usage) {
        // super(...): calls the parent class constructor to set the inherited fields.
        super(accountNumber, accountHolder);
        // Calls the validated setter so invalid values are rejected.
        setUsage(usage);
    }

    // Getter: lets other classes read the private field.
    public double getUsage() {
        return usage;
    }

    // Setter: validates the value first, then stores it (this = the current object).
    public void setUsage(double usage) {
        if (usage < 0) {
            throw new IllegalArgumentException("Internet usage cannot be negative.");
        }
        this.usage = usage;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    public double calculateBill() {
        if (usage <= includedGb) {
            return basePrice;
        }
        return basePrice + (usage - includedGb) * extraRate;
    }

    // @Override: replaces the parent's method with this class's own version (polymorphism).
    @Override
    // toString: the text used when the object is printed or joined to a String.
    public String toString() {
        return "Internet (" + plain(usage) + " GB)";
    }
}

// Driver class: its main() runs this program.
class UtilityBillingDemo {
    // static: a helper called without creating an object. Formats a number as money.
    static String money(double amount) {
        // %,.2f = thousands commas and 2 decimal places (e.g., 1,500.00).
        return String.format("%,.2f", amount);
    }

    // static helper: prints the entries two per line, separated by ' | '.
    static void printEntries(String[] entries) {
        for (int i = 0; i < entries.length; i++) {
            System.out.print(entries[i]);
            // New line after every second entry and after the last one.
            if (i % 2 == 1 || i == entries.length - 1) {
                System.out.println();
            } else {
                System.out.print(" | ");
            }
        }
    }

    // main: starts this program by calling run() with a new Scanner.
    public static void main(String[] args) {
        run(new Scanner(System.in));
    }

    // run: does the work of this program, reading input from the shared Scanner.
    public static void run(Scanner input) {
        // try: run code that might throw an exception.
        try {
            int count = Week15_f_activity2.readNumber(input, "How many utility accounts? (1-10): ", 1, 10);
            // Array of parent-class references: each slot can hold any child object.
            UtilityAccount[] accounts = new UtilityAccount[count];

            for (int i = 1; i <= count; i++) {
                System.out.println("Account " + i);
                int type = Week15_f_activity2.readNumber(input, "  Type [1] Electricity [2] Water [3] Internet: ", 1, 3);
                String number = Week15_f_activity2.readText(input, "  Account number: ");
                String holder = Week15_f_activity2.readText(input, "  Account holder: ");
                if (type == 1) {
                    double usage = Week15_f_activity2.readDecimal(input, "  Usage (kWh): ", 0, Double.MAX_VALUE);
                    // Store a child object in a parent-type slot (upcasting).
                    accounts[i - 1] = new ElectricityAccount(number, holder, usage);
                } else if (type == 2) {
                    double usage = Week15_f_activity2.readDecimal(input, "  Usage (cubic meters): ", 0, Double.MAX_VALUE);
                    accounts[i - 1] = new WaterAccount(number, holder, usage);
                } else {
                    double usage = Week15_f_activity2.readDecimal(input, "  Usage (GB): ", 0, Double.MAX_VALUE);
                    accounts[i - 1] = new InternetAccount(number, holder, usage);
                }
            }

            System.out.println();

            String[] entries = new String[accounts.length + 1];
            double highestBill = -1;
            String highestName = "";

            for (int i = 0; i < accounts.length; i++) {
                // Polymorphism: calls the correct calculateBill() for each account type.
                double bill = accounts[i].calculateBill();
                entries[i] = accounts[i] + ": PHP " + money(bill);
                if (bill > highestBill) {
                    highestBill = bill;
                    // getSimpleName(): gets the actual child class name (e.g., Car) at runtime.
                    highestName = accounts[i].getClass().getSimpleName().replace("Account", "");
                }
            }
            entries[accounts.length] = "Highest bill: " + highestName + ", PHP " + money(highestBill);

            printEntries(entries);
        // catch: runs if invalid data threw an IllegalArgumentException; shows its message.
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
