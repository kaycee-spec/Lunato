package com.mycompany.week14_F_Activity1_Program1_to_10; 

import java.util.*; 

public class Week14_F_Activity1_Program1_to_10 { 
    static int readNumber(Scanner input, String message, int min, int max) {
        while (true) { // infinite loop; only "return" gets us out
            System.out.print(message); // print without a newline
            try { // try block: code that might throw an error
                int value = Integer.parseInt(input.nextLine().trim()); // read a line, remove spaces, convert text to int
                if (value >= min && value <= max) return value; // && = AND; valid range -> send value back
            } catch (NumberFormatException ignored) { } // runs if text isn't a number; empty block = do nothing

            System.out.println("Invalid input. Enter a number from " + min + " to " + max + "."); // + joins strings and numbers
        }
    }

    public static void main(String[] args) { // program entry point
        Scanner input = new Scanner(System.in); // Scanner object that reads keyboard input
        int choice = -1; // starts at -1 so the loop runs at least once

        while (choice != 0) { // keep showing the menu until the user picks 0
            System.out.println("---- | WEEK 14 - F-ACTIVITY 1 - OOP | ----"); // menu title
            System.out.println("[1] Exam Score Statistics");
            System.out.println("[2] Store Stock Reorder Report");
            System.out.println("[3] Branch Sales Matrix");
            System.out.println("[4] Classroom Seat Booking");
            System.out.println("[5] Temperature Monitoring");
            System.out.println("[6] Shopping Cart and Checkout");
            System.out.println("[7] Warehouse Stock Transfers");
            System.out.println("[8] Student Performance Analyzer");
            System.out.println("[9] Consecutive Theater Reservations");
            System.out.println("[10] Weekly Inventory and Lost Sales");
            System.out.println("[0] Exit");

            choice = readNumber(input, "Choice: ", 0, 10); // ask for a validated number from 0 to 10

            System.out.println(); // blank line

            // if / else if chain: run the program that matches the choice
            if (choice == 1) { // == compares values
                Lab01.run(input); // call the static run method of class Lab01
            } else if (choice == 2) {
                Lab02.run(input);
            } else if (choice == 3) {
                Lab03.run(input);
            } else if (choice == 4) {
                Lab04.run(input);
            } else if (choice == 5) {
                Lab05.run(input);
            } else if (choice == 6) {
                Lab06.run(input);
            } else if (choice == 7) {
                Lab07.run(input);
            } else if (choice == 8) {
                Lab08.run(input);
            } else if (choice == 9) {
                Lab09.run(input);
            } else if (choice == 10) {
                Lab10.run(input);
            } else { // only choice 0 is left
                System.out.println("Thank you for using the program");
            }
            System.out.println();
        }
    }
}

// Program 1: reads scores and computes the statistics
class Lab01 { // non-public class in the same file
    public static void run(Scanner sc) {
        System.out.println("\nProgram 1: Exam Score Statistics"); // \n = new line character
        int n = Input.readInt(sc, "Students: ", 1, 50); // number of students (1-50)
        int[] scores = new int[n]; // array of n integers, all start at 0
        for (int i = 0; i < n; i++) { // for (start; condition; step)
            scores[i] = Input.readInt(sc, "Score " + (i + 1) + ": ", 0, 100); // arrays start at index 0, so show i+1
        }

        int total = 0; // running sum
        int highest = scores[0]; // assume first score is highest/lowest, then compare
        int lowest = scores[0];
        int passed = 0; // counter of passing students
        for (int i = 0; i < n; i++) {
            total += scores[i]; // += adds to the variable
            if (scores[i] > highest) highest = scores[i]; // new highest found
            if (scores[i] < lowest) lowest = scores[i]; // new lowest found
            if (scores[i] >= 75) passed++; // ++ adds 1
        }

        System.out.printf("Average: %.2f%n", (double) total / n); // %.2f = 2 decimals, %n = new line; (double) casts so division keeps decimals
        System.out.println("Highest: " + highest + " Lowest: " + lowest);
        System.out.println("Passed: " + passed + " Failed: " + (n - passed)); // failed = everyone else

        System.out.print("Top student numbers:");
        for (int i = 0; i < n; i++) {
            if (scores[i] == highest) System.out.print(" " + (i + 1)); // prints every tied top student
        }
        System.out.println();
    }
}

// Program 2: checks which items need reordering
class Lab02 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 2: Store Stock Reorder Report");
        String[] names = {"Notebook", "Pen", "Folder", "USB"}; // array created with initial values
        int[] stock = new int[4]; // current stock, filled by user
        int[] reorder = {5, 10, 5, 2}; // reorder level per item
        int[] target = {20, 30, 20, 10}; // stock level to restock up to

        for (int i = 0; i < names.length; i++) { // .length = size of the array
            stock[i] = Input.readInt(sc, names[i] + " stock: ", 0, 10000);
        }

        int totalStock = 0;
        int totalOrder = 0;
        for (int i = 0; i < names.length; i++) {
            int order = 0; // quantity to order for this item
            if (stock[i] <= reorder[i]) { // at or below reorder level
                order = target[i] - stock[i]; // order enough to reach target
            }
            totalStock += stock[i];
            totalOrder += order;
            System.out.println(names[i] + " stock=" + stock[i] + " order=" + order);
        }
        System.out.println("Total stock: " + totalStock);
        System.out.println("Total suggested order: " + totalOrder);
    }
}

// Program 3: 2D array of sales (3 branches x 5 days)
class Lab03 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 3: Branch Sales Matrix");
        int[][] sales = new int[3][5]; // 2D array: 3 rows (branches), 5 columns (days)
        for (int b = 0; b < 3; b++) { // outer loop = rows
            for (int d = 0; d < 5; d++) { // inner loop = columns
                sales[b][d] = Input.readInt(sc, "Branch " + (b + 1) + " day " + (d + 1) + ": ", 0, 1000000);
            }
        }

        int[] branchTotal = new int[3]; // total per row
        int[] dayTotal = new int[5]; // total per column
        int grandTotal = 0;
        for (int b = 0; b < 3; b++) {
            for (int d = 0; d < 5; d++) {
                branchTotal[b] += sales[b][d]; // add to branch total
                dayTotal[d] += sales[b][d]; // add to day total
                grandTotal += sales[b][d]; // add to overall total
            }
        }

        int highest = branchTotal[0]; // start with branch 1 as the highest
        for (int b = 0; b < 3; b++) {
            System.out.println("Branch " + (b + 1) + " PHP " + branchTotal[b]);
            if (branchTotal[b] > highest) highest = branchTotal[b];
        }
        for (int d = 0; d < 5; d++) {
            System.out.println("Day " + (d + 1) + " PHP " + dayTotal[d]);
        }
        System.out.println("Grand total PHP " + grandTotal);

        System.out.print("Top branch:");
        for (int b = 0; b < 3; b++) {
            if (branchTotal[b] == highest) System.out.print(" " + (b + 1)); // handles ties
        }
        System.out.println();
    }
}

// Program 4: seat booking (0 = empty, 1 = booked)
class Lab04 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 4: Classroom Seat Booking");
        int[][] seats = new int[4][5]; // 4 rows x 5 columns, all empty

        while (true) {
            System.out.println("1 Book 2 Cancel 3 Display 0 Exit");
            int choice = Input.readInt(sc, "Choice: ", 0, 3);
            if (choice == 0) break; // break = leave the loop

            if (choice < 3) { // 1 or 2 means book/cancel
                int row = Input.readInt(sc, "Row: ", 1, 4) - 1; // convert to 0-based index
                int col = Input.readInt(sc, "Column: ", 1, 5) - 1;
                int target = (choice == 1) ? 1 : 0; // ternary: condition ? valueIfTrue : valueIfFalse

                if (seats[row][col] == target) { // already in the desired state
                    System.out.println(target == 1 ? "Seat is already booked." : "Seat is already empty.");
                } else {
                    seats[row][col] = target; // update seat
                }
            }
            display(seats); // show seats after every action
        }
    }

    static void display(int[][] seats) {
        for (int[] row : seats) { // for-each: row is one 1D array from seats
            for (int seat : row) System.out.print(seat); // for-each over the values in the row
            System.out.println();
        }
        // Stream: flatten 2D into 1D, keep only zeros (-> is a lambda), count them
        long available = Arrays.stream(seats).flatMapToInt(Arrays::stream).filter(s -> s == 0).count();
        System.out.println("Available: " + available);
    }
}

// Program 5: temperature readings (3 sensors x 4 periods)
class Lab05 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 5: Temperature Monitoring");
        int[][] temperatures = new int[3][4];
        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                temperatures[s][p] = Input.readInt(sc, "Sensor " + (s + 1) + " period " + (p + 1) + ": ", -20, 60);
            }
        }

        int max = temperatures[0][0]; // start with the first reading
        for (int s = 0; s < 3; s++) {
            int total = 0; // resets for every sensor
            for (int p = 0; p < 4; p++) {
                total += temperatures[s][p];
                if (temperatures[s][p] > max) max = temperatures[s][p]; // track the maximum
            }
            System.out.printf("Sensor %d average: %.2f%n", s + 1, total / 4.0); // 4.0 makes it decimal division
        }
        System.out.println("Maximum temperature: " + max);

        for (int s = 0; s < 3; s++) { // alert for readings above 35
            for (int p = 0; p < 4; p++) {
                if (temperatures[s][p] > 35) {
                    System.out.println("ALERT sensor " + (s + 1) + " period " + (p + 1)
                            + " temperature " + temperatures[s][p]);
                }
            }
        }

        for (int s = 0; s < 3; s++) { // show where the maximum occurred
            for (int p = 0; p < 4; p++) {
                if (temperatures[s][p] == max) {
                    System.out.println("Maximum at sensor " + (s + 1) + " period " + (p + 1));
                }
            }
        }
    }
}

// Program 6: shopping cart using parallel arrays (same index = same product)
class Lab06 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 6: Shopping Cart and Checkout");
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[4]; // quantity of each product in the cart

        while (true) {
            showProducts(names, prices, stock, cart);
            System.out.println("1 Add 2 Remove 3 View 4 Pay 0 Cancel");
            int choice = Input.readInt(sc, "Choice: ", 0, 4);

            if (choice == 0) {
                System.out.println("Sale cancelled. Stock unchanged.");
                break;
            } else if (choice == 1) { // add to cart
                int i = Input.readInt(sc, "Product number: ", 1, 4) - 1;
                int qty = Input.readInt(sc, "Quantity: ", 1, 10000);
                if (qty > stock[i] - cart[i]) { // can't exceed remaining stock
                    System.out.println("Not enough stock.");
                } else {
                    cart[i] += qty;
                }
            } else if (choice == 2) { // remove from cart
                int i = Input.readInt(sc, "Product number: ", 1, 4) - 1;
                int qty = Input.readInt(sc, "Quantity: ", 1, 10000);
                if (qty > cart[i]) {
                    System.out.println("Cannot remove more than the cart quantity.");
                } else {
                    cart[i] -= qty;
                }
            } else if (choice == 3) {
                viewCart(names, prices, cart);
            } else { // choice 4: pay
                if (pay(sc, names, prices, stock, cart)) break; // leave only if payment succeeded
            }
        }
    }

    // Lists every product with price, stock and cart quantity
    static void showProducts(String[] names, int[] prices, int[] stock, int[] cart) {
        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + " " + names[i] + " PHP " + prices[i]
                    + " stock=" + stock[i] + " cart=" + cart[i]);
        }
    }

    // Returns the total cost of everything in the cart
    static int subtotal(int[] prices, int[] cart) {
        int sum = 0;
        for (int i = 0; i < cart.length; i++) {
            sum += prices[i] * cart[i]; // price x quantity
        }
        return sum;
    }

    // Prints only the items that are in the cart
    static void viewCart(String[] names, int[] prices, int[] cart) {
        for (int i = 0; i < cart.length; i++) {
            if (cart[i] > 0) {
                System.out.println(names[i] + " x " + cart[i] + " = PHP " + (prices[i] * cart[i]));
            }
        }
        System.out.println("Cart subtotal PHP " + subtotal(prices, cart));
    }

    // Returns true only when the sale is completed
    static boolean pay(Scanner sc, String[] names, int[] prices, int[] stock, int[] cart) {
        int sub = subtotal(prices, cart);
        if (sub == 0) {
            System.out.println("Cart is empty.");
            return false; // payment did not happen
        }

        // All money is computed in centavos (whole numbers avoid decimal errors)
        int subCentavos = sub * 100;
        int discount = 0;
        if (sub >= 1000) { // 10% discount for 1000 pesos or more
            discount = (subCentavos * 10 + 50) / 100; // 10 percent, rounded half up (integer division)
        }
        int total = subCentavos - discount;
        System.out.println("Subtotal PHP " + money(subCentavos) + " Discount PHP " + money(discount)
                + " Total PHP " + money(total));

        int cash = Input.readInt(sc, "Cash payment in whole pesos: ", 0, 1000000);
        if (cash * 100 < total) { // compare in centavos
            System.out.println("Insufficient payment.");
            return false;
        }

        System.out.println("RECEIPT");
        for (int i = 0; i < cart.length; i++) {
            if (cart[i] > 0) {
                stock[i] -= cart[i]; // deduct sold items from stock (arrays are passed by reference, so this changes the original)
                System.out.println(names[i] + " x " + cart[i] + " remaining stock=" + stock[i]);
            }
        }
        System.out.println("Paid PHP " + money(cash * 100) + " Change PHP " + money(cash * 100 - total));
        return true;
    }

    // Converts centavos to a "pesos.centavos" string, e.g. 12345 -> "123.45"
    static String money(int centavos) {
        return String.format("%d.%02d", centavos / 100, centavos % 100); // %02d = 2 digits, padded with 0; % = remainder
    }
}

// Program 7: transfers stock between warehouses
class Lab07 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 7: Warehouse Stock Transfers");
        int[][] stock = { // 2D array with initial values: 3 warehouses x 4 products
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        int[][] history = new int[50][4]; // source, destination, product, quantity
        int count = 0; // number of transfers recorded
        int startTotal = total(stock); // used later to check stock is conserved

        while (true) {
            System.out.println("1 Transfer 2 Stock 3 History 0 Exit");
            int choice = Input.readInt(sc, "Choice: ", 0, 3);
            if (choice == 0) break;

            if (choice == 1) {
                int from = Input.readInt(sc, "Source warehouse: ", 1, 3) - 1;
                int to = Input.readInt(sc, "Destination warehouse: ", 1, 3) - 1;
                int product = Input.readInt(sc, "Product: ", 1, 4) - 1;
                int qty = Input.readInt(sc, "Quantity: ", 1, 1000);
                if (transfer(stock, history, count, from, to, product, qty)) count++; // only count successful transfers
            } else if (choice == 2) {
                showStock(stock);
            } else {
                showHistory(history, count);
            }
            System.out.println("Stock conserved: " + (total(stock) == startTotal) + " total=" + total(stock)); // true if nothing was lost or created
        }
    }

    // Checks everything first, then updates both warehouses
    static boolean transfer(int[][] stock, int[][] history, int count,
                            int from, int to, int product, int qty) {
        if (from == to) { // validation checks, one at a time
            System.out.println("Rejected: warehouses must be different.");
        } else if (qty > stock[from][product]) {
            System.out.println("Rejected: not enough source stock.");
        } else if (stock[to][product] + qty > 1000) {
            System.out.println("Rejected: destination capacity is 1000.");
        } else if (count >= history.length) { // history array is full
            System.out.println("Rejected: history is full.");
        } else { // all checks passed
            stock[from][product] -= qty; // remove from source
            stock[to][product] += qty; // add to destination
            history[count][0] = from + 1; // save a record (1-based numbers for display)
            history[count][1] = to + 1;
            history[count][2] = product + 1;
            history[count][3] = qty;
            System.out.println("Transfer recorded.");
            return true; // success
        }
        return false; // reached only when one of the checks failed
    }

    // Adds up every number in the stock table
    static int total(int[][] stock) {
        int sum = 0;
        for (int w = 0; w < stock.length; w++) { // stock.length = number of rows
            for (int p = 0; p < stock[w].length; p++) { // stock[w].length = columns in that row
                sum += stock[w][p];
            }
        }
        return sum;
    }

    // Prints each warehouse's stock, then each product's total
    static void showStock(int[][] stock) {
        for (int w = 0; w < stock.length; w++) {
            System.out.print("Warehouse " + (w + 1) + ":");
            for (int p = 0; p < stock[w].length; p++) {
                System.out.print(" " + stock[w][p]);
            }
            System.out.println();
        }
        for (int p = 0; p < 4; p++) { // loop by column to total each product
            int sum = 0;
            for (int w = 0; w < 3; w++) {
                sum += stock[w][p];
            }
            System.out.println("Product " + (p + 1) + " total=" + sum);
        }
    }

    // Prints all recorded transfers
    static void showHistory(int[][] history, int count) {
        if (count == 0) System.out.println("No transfers yet."); // if without braces: applies to the next statement only
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + " from=" + history[i][0] + " to=" + history[i][1]
                    + " product=" + history[i][2] + " quantity=" + history[i][3]);
        }
    }
}

// Program 8: ranks students by average using a bubble sort
class Lab08 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 8: Student Performance Analyzer");
        int n = Input.readInt(sc, "Students: ", 2, 10);
        int[][] marks = new int[n][4]; // n students x 4 subjects
        double[] average = new double[n]; // decimal averages
        int[] order = new int[n]; // student indices, to be sorted

        for (int i = 0; i < n; i++) {
            int total = 0;
            for (int j = 0; j < 4; j++) {
                marks[i][j] = Input.readInt(sc, "Student " + (i + 1) + " subject " + (j + 1) + ": ", 0, 100);
                total += marks[i][j];
            }
            average[i] = total / 4.0;
            order[i] = i; // start with the original order 0,1,2,...
        }

        // Bubble sort the indices, highest average first
        for (int pass = 0; pass < n - 1; pass++) { // each pass pushes the lowest to the end
            for (int i = 0; i < n - 1 - pass; i++) { // end shrinks because sorted items are at the back
                if (average[order[i]] < average[order[i + 1]]) { // out of order? then swap
                    int temp = order[i]; // temp variable used for swapping
                    order[i] = order[i + 1];
                    order[i + 1] = temp;
                }
            }
        }

        int rank = 1;
        for (int i = 0; i < n; i++) {
            int s = order[i]; // the student at this sorted position
            if (i > 0 && average[s] != average[order[i - 1]]) rank = i + 1; // new rank only if the average differs (ties share rank)
            String status = isQualified(marks[s], average[s]) ? "Qualified" : "Not Qualified"; // ternary
            System.out.printf("Rank %d Student %d Average %.2f %s%n", rank, s + 1, average[s], status); // %s = String
        }

        double[] subjectAverage = new double[4];
        for (int j = 0; j < 4; j++) { // column-wise: loop subjects on the outside
            int total = 0;
            for (int i = 0; i < n; i++) {
                total += marks[i][j];
            }
            subjectAverage[j] = (double) total / n;
            System.out.printf("Subject %d average %.2f%n", j + 1, subjectAverage[j]);
        }

        double lowest = subjectAverage[0];
        for (int j = 1; j < 4; j++) {
            if (subjectAverage[j] < lowest) lowest = subjectAverage[j];
        }
        System.out.print("Lowest average subject:");
        for (int j = 0; j < 4; j++) {
            if (subjectAverage[j] == lowest) System.out.print(" " + (j + 1)); // prints ties too
        }
        System.out.println();
    }

    // Qualified = no subject below 60 AND average of at least 75
    static boolean isQualified(int[] scores, double average) {
        for (int j = 0; j < scores.length; j++) {
            if (scores[j] < 60) return false; // one failing subject disqualifies immediately
        }
        return average >= 75; // returns true or false directly
    }
}

// Program 9: books groups of seats that must be side by side
class Lab09 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 9: Consecutive Theater Reservations");
        int[][] seats = new int[5][8]; // 0 = available, otherwise booking ID
        int nextId = 1; // ID given to the next booking

        while (true) {
            System.out.println("1 Book group 2 Cancel ID 3 Display 0 Exit");
            int choice = Input.readInt(sc, "Choice: ", 0, 3);
            if (choice == 0) break;

            if (choice == 1) {
                int size = Input.readInt(sc, "Group size: ", 1, 8);
                if (book(seats, size, nextId)) {
                    nextId++; // use a new ID only after a successful booking
                } else {
                    System.out.println("No consecutive block available.");
                }
            } else if (choice == 2) {
                int id = Input.readInt(sc, "Booking ID: ", 1, 1000000);
                int cancelled = cancel(seats, id); // returns how many seats were freed
                if (cancelled == 0) {
                    System.out.println("Unknown or already cancelled ID.");
                } else {
                    System.out.println("Cancelled seats: " + cancelled);
                }
            }
            display(seats);
        }
    }

    // Finds the first free block, row by row, left to right
    static boolean book(int[][] seats, int size, int id) {
        for (int r = 0; r < seats.length; r++) {
            int free = 0; // consecutive free seats counted so far in this row
            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c] == 0) {
                    free++; // another free seat in a row
                } else {
                    free = 0; // a taken seat breaks the streak
                }
                if (free == size) { // found a block big enough
                    int start = c - size + 1; // first seat index of the block
                    for (int k = start; k <= c; k++) {
                        seats[r][k] = id; // mark the seats with the booking ID
                    }
                    System.out.println("Booking " + id + " row " + (r + 1) + " seats " + (start + 1) + " to " + (c + 1));
                    return true;
                }
            }
        }
        return false; // no block found in any row
    }

    // Frees every seat with this ID and returns how many were freed
    static int cancel(int[][] seats, int id) {
        int count = 0;
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c] == id) {
                    seats[r][c] = 0; // back to available
                    count++;
                }
            }
        }
        return count;
    }

    // Prints the seat grid and the number of free seats
    static void display(int[][] seats) {
        int available = 0;
        for (int r = 0; r < seats.length; r++) {
            System.out.print(" ");
            for (int c = 0; c < seats[r].length; c++) {
                System.out.print(" " + seats[r][c]);
                if (seats[r][c] == 0) available++;
            }
            System.out.println();
        }
        System.out.println("Available seats: " + available);
    }
}

// Program 10: simulates 7 days of stock for 3 products
class Lab10 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 10: Weekly Inventory and Lost Sales");
        int[] stock = {10, 15, 20}; // current stock (changes daily)
        int[] reorder = {5, 5, 5}; // low-stock threshold
        int[] price = {100, 50, 25};
        int[] opening = {10, 15, 20}; // original stock, kept for the balance check

        int[][] received = new int[3][7]; // [product][day] tables
        int[][] demand = new int[3][7];
        int[][] sold = new int[3][7];
        int[][] closing = new int[3][7];

        // Simulate each day in order
        for (int d = 0; d < 7; d++) {
            for (int p = 0; p < 3; p++) {
                System.out.println("Day " + (d + 1) + " product " + (p + 1));
                received[p][d] = Input.readInt(sc, "Delivery: ", 0, 1000);
                demand[p][d] = Input.readInt(sc, "Demand: ", 0, 1000);

                int available = stock[p] + received[p][d]; // what can be sold today
                sold[p][d] = Math.min(demand[p][d], available); // can't sell more than available
                closing[p][d] = available - sold[p][d]; // leftover stock
                stock[p] = closing[p][d]; // carry over to the next day

                System.out.println("Sold=" + sold[p][d] + " Lost=" + (demand[p][d] - sold[p][d]) // lost sales = demand we couldn't meet
                        + " Closing=" + closing[p][d]);
            }
        }

        // Report per product
        for (int p = 0; p < 3; p++) {
            int delivered = 0;
            int units = 0;
            int lost = 0;
            for (int d = 0; d < 7; d++) {
                delivered += received[p][d];
                units += sold[p][d];
                lost += demand[p][d] - sold[p][d];
            }
            boolean balanced = opening[p] + delivered - units == stock[p]; // boolean = true/false; checks opening + in - out = final
            System.out.println("Product " + (p + 1) + " sold=" + units + " lost=" + lost
                    + " revenue PHP " + (units * price[p]) + " final=" + stock[p] + " balanced=" + balanced);
            if (stock[p] <= reorder[p]) {
                System.out.println("LOW STOCK product " + (p + 1));
            }
        }

        // Report per day
        int[] dayRevenue = new int[7];
        int highest = 0;
        int weekRevenue = 0;
        for (int d = 0; d < 7; d++) {
            for (int p = 0; p < 3; p++) {
                dayRevenue[d] += sold[p][d] * price[p]; // units sold x price
            }
            weekRevenue += dayRevenue[d];
            if (dayRevenue[d] > highest) highest = dayRevenue[d];
            System.out.println("Day " + (d + 1) + " revenue PHP " + dayRevenue[d]);
        }
        System.out.println("Weekly revenue PHP " + weekRevenue);

        System.out.print("Highest revenue day:");
        for (int d = 0; d < 7; d++) {
            if (dayRevenue[d] == highest) System.out.print(" " + (d + 1)); // prints ties too
        }
        System.out.println();
    }
}

// Helper class used by all labs to read validated integers
class Input {
    static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) { // is the next token an integer?
                int value = sc.nextInt(); // read it
                if (value >= min && value <= max) return value; // in range -> done
            } else {
                sc.next(); // discard the invalid word so the loop doesn't repeat forever
            }
            System.out.println("Invalid input. Enter " + min + " to " + max + ".");
        }
    }
}
