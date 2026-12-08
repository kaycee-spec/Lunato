package com.mycompany.week14_f_activity1_program1_to_10;

import java.util.Scanner;

public class Week14_F_Activity1_Program1_to_10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // This one controls whether the big loop below keeps going.
        boolean keepRunning = true;

        while (keepRunning) {
            printMenu(); // display the menu

            // Ask the user for a number from 1 to 10 and store it
            int choice = getValidInt(sc, "Choose a program (1-10): ", 1, 10);

            switch (choice) {
                case 1: runProgram1(sc); break;
                case 2: runProgram2(sc); break;
                case 3: runProgram3(sc); break;
                case 4: runProgram4(sc); break;
                case 5: runProgram5(sc); break;
                case 6: runProgram6(sc); break;
                case 7: runProgram7(sc); break;
                case 8: runProgram8(sc); break;
                case 9: runProgram9(sc); break;
                case 10: runProgram10(sc); break;
            }

            // If the user says N, this returns false and the loop stops
            keepRunning = askToContinue(sc);
        }

        System.out.println("Program terminated. Goodbye!");
        sc.close(); // close the Scanner 
    }

    // "private" = only this class can use this method.
    private static void printMenu() {

        System.out.println("   WEEK 14 - JAVA ARRAYS ACTIVITY MENU");

        System.out.println(" 1. Program 1: Exam Score Statistics");
        System.out.println(" 2. Program 2: Store Stock Reorder Report");
        System.out.println(" 3. Program 3: Branch Sales Matrix");
        System.out.println(" 4. Program 4: Classroom Seat Booking");
        System.out.println(" 5. Program 5: Temperature Monitoring");
        System.out.println(" 6. Program 6: Shopping Cart and Checkout");
        System.out.println(" 7. Program 7: Warehouse Stock Transfers");
        System.out.println(" 8. Program 8: Student Performance Analyzer");
        System.out.println(" 9. Program 9: Consecutive Theater Reservations");
        System.out.println("10. Program 10: Weekly Inventory and Lost Sales");
        
    }

    // This method keeps asking until the user types a whole number between min and max.
    // The things inside ( ) are parameters = the inputs the method needs.
    public static int getValidInt(Scanner sc, String prompt, int min, int max) {
        while (true) { // runs forever until "return" ends it
            System.out.print(prompt); 

            // hasNextInt()- check the next piece of input
            if (sc.hasNextInt()) {
                int val = sc.nextInt(); // read the number
                // && means AND: both conditions must be true
                if (val >= min && val <= max) {
                    return val; // send the answer back and leave the method
                }
            } else {
                sc.next(); //it will read next tokens
            }
            // If we reach this line, the input was wrong, so the loop asks again.
            System.out.println("Invalid input. Must be between " + min + " and " + max + ".");
        }
    }

    // Asks "Do you want to continue?" and returns true (yes) or false (no).
    public static boolean askToContinue(Scanner sc) {
        while (true) {
            System.out.print("\nDo you want to continue? (Y/N): ");

            // next() reads one word, trim() removes spaces, toUpperCase() 
            String input = sc.next().trim().toUpperCase();

            // For Strings, use .equals() to compare (never ==).
            // || means OR: only one of the conditions needs to be true.
            if (input.equals("Y") || input.equals("YES")) {
                return true;
            } else if (input.equals("N") || input.equals("NO")) {
                return false;
            }
            System.out.println("Invalid choice. Please enter Y or N.");
        }
    }

    private static void printMatrix(int[][] grid) {
        for (int[] row : grid) {

            // StringBuilder = it build one line of text piece by piece.
            StringBuilder line = new StringBuilder();

            // start at c = 0, continue while c < row.length, add 1 each time
            for (int c = 0; c < row.length; c++) {
                if (c > 0) line.append(' '); // add a space BETWEEN numbers (not before the first)
                line.append(row[c]);          // add the number to the line
            }
            System.out.println(line); 
        }
    }

    /** Counts how many cells in a 2D int array are zero. */
    private static int countZeros(int[][] grid) {
        int count = 0;
        for (int[] row : grid) {      // go through each row
            for (int v : row) {       // go through each value in that row
                if (v == 0) count++;  // count++ means "add 1 to count"
            }
        }
        return count; // give the total back
    }

    // PROGRAM 1: EXAM SCORE STATISTICS
    public static void runProgram1(Scanner sc) {
        System.out.println("\n--- Program 1: Exam Score Statistics ---");
        int n = getValidInt(sc, "Students: ", 1, 50); 

        int[] scores = new int[n];

        // Array indexes start at 0, so i goes 0, 1, 2 
        for (int i = 0; i < n; // used to see "Score 1" instead of "Score 0"
            scores[i] = getValidInt(sc, "Score " + (i + 1) + ": ", 0, 100);
        }

        int sum = 0;
        int highest = scores[0];
        int lowest = scores[0];
        int passCount = 0;
        int failCount = 0;

        for (int s : scores) {
            sum += s;                       // += adds
            if (s > highest) highest = s;   // found a new highest
            if (s < lowest) lowest = s;     // found a new lowest
            if (s >= 75) passCount++;       // 75 or more = pass
            else failCount++;               // otherwise = fail
        }

        // printf = formatted print. %.2f 
        // (double) sum / n = "casting": turn sum into a decimal first so we don't lose
        System.out.printf("Average: %.2f%n", (double) sum / n);
        System.out.println("Highest: " + highest + " Lowest: " + lowest);
        System.out.println("Passed: " + passCount + " Failed: " + failCount);

        System.out.print("Top student numbers:"); //tie scores
        for (int i = 0; i < n; i++) {
            if (scores[i] == highest) System.out.print(" " + (i + 1)); // == compares numbers
        }
        System.out.println(); 
    }

    // PROGRAM 2: STORE STOCK REORDER REPORT
    public static void runProgram2(Scanner sc) {
        System.out.println("\n--- Program 2: Store Stock Reorder Report ---");
        String[] names = {"Notebook", "Pen", "Folder", "USB"}; // {} = starting values
        int[] reorder = {5, 10, 5, 2};    // if stock is at or below this, we must reorder
        int[] target = {20, 30, 20, 10};  // the stock level we want to reach
        int[] stock = new int[names.length]; // names.length = number of items (4)

        for (int i = 0; i < names.length; i++) {
            stock[i] = getValidInt(sc, names[i] + " stock: ", 0, 10000);
        }

        int totalStock = 0;
        int totalSuggestedOrder = 0;
        for (int i = 0; i < names.length; i++) {
            int orderQty = (stock[i] <= reorder[i]) ? target[i] - stock[i] : 0;
            totalStock += stock[i];
            totalSuggestedOrder += orderQty;
            System.out.println(names[i] + " stock=" + stock[i] + " order=" + orderQty);
        }

        System.out.println("Total stock: " + totalStock);
        System.out.println("Total suggested order: " + totalSuggestedOrder);
    }

    // PROGRAM 3: BRANCH SALES MATRIX
    public static void runProgram3(Scanner sc) {
        System.out.println("\n--- Program 3: Branch Sales Matrix ---");
        // "final" = a constant. Its value can never change after being set.
        final int BRANCHES = 3;
        final int DAYS = 5;
        // 2D array = a table. sales[branch][day]. 3 rows x 5 columns.
        int[][] sales = new int[BRANCHES][DAYS];

        // Nested loop: the outer loop picks the row (branch),
        // the inner loop goes through every column (day) of that row.
        for (int b = 0; b < BRANCHES; b++) {
            for (int d = 0; d < DAYS; d++) {
                sales[b][d] = getValidInt(sc, "Branch " + (b + 1) + " day " + (d + 1) + ": ", 0, 1000000);
            }
        }

        int[] branchTotals = new int[BRANCHES]; // total of each row
        int[] dayTotals = new int[DAYS];        // total of each column
        int grandTotal = 0;                     // total of everything

        for (int b = 0; b < BRANCHES; b++) {
            for (int d = 0; d < DAYS; d++) {
                branchTotals[b] += sales[b][d]; // add this cell to its branch total
                dayTotals[d] += sales[b][d];    // add this cell to its day total
                grandTotal += sales[b][d];      // add this cell to the grand total
            }
        }

        // Find the biggest branch total. Start with the first one, compare the rest.
        int maxBranchTotal = branchTotals[0];
        for (int b = 1; b < BRANCHES; b++) {
            if (branchTotals[b] > maxBranchTotal) maxBranchTotal = branchTotals[b];
        }

        for (int b = 0; b < BRANCHES; b++) {
            System.out.println("Branch " + (b + 1) + " PHP " + branchTotals[b]);
        }
        for (int d = 0; d < DAYS; d++) {
            System.out.println("Day " + (d + 1) + " PHP " + dayTotals[d]);
        }
        System.out.println("Grand total PHP " + grandTotal);

        // Print every branch that matches the max (handles ties).
        System.out.print("Top branch:");
        for (int b = 0; b < BRANCHES; b++) {
            if (branchTotals[b] == maxBranchTotal) System.out.print(" " + (b + 1));
        }
        System.out.println();
    }

    // PROGRAM 4: CLASSROOM SEAT BOOKING
    public static void runProgram4(Scanner sc) {
        System.out.println("\n--- Program 4: Classroom Seat Booking ---");
        // 4 rows x 5 columns. 0 = empty seat, 1 = booked seat.
        int[][] seats = new int[4][5];

        while (true) { // menu loop, leaves only when "break" runs
            System.out.println("1 Book 2 Cancel 3 Display 0 Exit");
            int choice = getValidInt(sc, "Choice: ", 0, 3);

            if (choice == 0) {
                break; // exit the loop (and so the program)
            }
            if (choice == 3) {
                displayClassroomSeats(seats);
                continue; // skip the rest and go back to the top of the loop
            }

            // Subtract 1 because the user types 1-4 but array positions start at 0.
            int r = getValidInt(sc, "Row: ", 1, 4) - 1;
            int c = getValidInt(sc, "Column: ", 1, 5) - 1;
            String label = "Seat (" + (r + 1) + "," + (c + 1) + ")"; // text for messages

            if (choice == 1) { // BOOK
                if (seats[r][c] == 1) {
                    System.out.println("Error: " + label + " is already booked.");
                } else {
                    seats[r][c] = 1; // mark as booked
                }
            } else { // CANCEL (choice 2)
                if (seats[r][c] == 0) {
                    System.out.println("Error: " + label + " is already empty.");
                } else {
                    seats[r][c] = 0; // mark as empty
                }
            }
            displayClassroomSeats(seats);
        }
    }

    // Shows the seat grid and how many seats are still empty (zeros).
    private static void displayClassroomSeats(int[][] seats) {
        printMatrix(seats);
        System.out.println("Available: " + countZeros(seats));
    }

    // PROGRAM 5: TEMPERATURE MONITORING
    public static void runProgram5(Scanner sc) {
        System.out.println("\n--- Program 5: Temperature Monitoring ---");
        final int SENSORS = 3;
        final int PERIODS = 4;
        int[][] temperatures = new int[SENSORS][PERIODS];
        // Integer.MIN_VALUE = the smallest int possible, so ANY real temperature beats it.
        int maxTemp = Integer.MIN_VALUE;

        for (int s = 0; s < SENSORS; s++) {
            int sum = 0; // resets for each sensor
            for (int p = 0; p < PERIODS; p++) {
                temperatures[s][p] = getValidInt(sc, "Sensor " + (s + 1) + " period " + (p + 1) + ": ", -20, 60);
                sum += temperatures[s][p];
                if (temperatures[s][p] > maxTemp) maxTemp = temperatures[s][p];
            }
            // %d would be for whole numbers; here %d = sensor number, %.2f = average
            System.out.printf("Sensor %d average: %.2f%n", (s + 1), (double) sum / PERIODS);
        }

        System.out.println("Maximum temperature: " + maxTemp);

        // Look for readings above 35 and remember if we found any.
        boolean anyAlert = false;
        for (int s = 0; s < SENSORS; s++) {
            for (int p = 0; p < PERIODS; p++) {
                if (temperatures[s][p] > 35) {
                    System.out.println("ALERT sensor " + (s + 1) + " period " + (p + 1)
                            + " temperature " + temperatures[s][p]);
                    anyAlert = true;
                }
            }
        }
        // "!" means NOT. So: if anyAlert is NOT true...
        if (!anyAlert) System.out.println("No alerts.");

        // Show where the maximum happened (could be more than one spot).
        for (int s = 0; s < SENSORS; s++) {
            for (int p = 0; p < PERIODS; p++) {
                if (temperatures[s][p] == maxTemp) {
                    System.out.println("Maximum at sensor " + (s + 1) + " period " + (p + 1));
                }
            }
        }
    }

    // PROGRAM 6: SHOPPING CART AND CHECKOUT
    public static void runProgram6(Scanner sc) {
        System.out.println("\n--- Program 6: Shopping Cart and Checkout ---");
        // Parallel arrays again: index 0 = USB, 1 = Notebook, 2 = Pen, 3 = Folder.
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};              // how many the store has
        int[] cart = new int[names.length];          // how many the customer picked (starts at 0)

        while (true) {
            showProducts(names, prices, stock, cart);
            System.out.println("1 Add 2 Remove 3 View 4 Pay 0 Cancel");
            int choice = getValidInt(sc, "Choice: ", 0, 4);

            if (choice == 0) {
                System.out.println("Order cancelled. Stock unchanged.");
                break;

            } else if (choice == 1) { // ADD to cart
                int idx = getValidInt(sc, "Product number: ", 1, 4) - 1;
                // How many more can we add? (store stock minus what's already in the cart)
                int availableToAdd = stock[idx] - cart[idx];
                if (availableToAdd <= 0) {
                    System.out.println("No additional stock available for " + names[idx] + ".");
                    continue; // back to the top of the loop
                }
                int qty = getValidInt(sc, "Quantity: ", 1, availableToAdd);
                cart[idx] += qty;

            } else if (choice == 2) { // REMOVE from cart
                int idx = getValidInt(sc, "Product number: ", 1, 4) - 1;
                if (cart[idx] == 0) {
                    System.out.println("Item is not in the cart.");
                    continue;
                }
                int qty = getValidInt(sc, "Quantity: ", 1, cart[idx]);
                cart[idx] -= qty; // same as cart[idx] = cart[idx] - qty

            } else if (choice == 3) { // VIEW subtotal
                System.out.println("Cart subtotal PHP " + calculateSubtotal(prices, cart));

            } else { // choice 4 = PAY
                int subtotalPesos = calculateSubtotal(prices, cart);
                if (subtotalPesos == 0) {
                    System.out.println("Cart is empty. Cannot checkout.");
                    continue;
                }

                long subtotalCentavos = subtotalPesos * 100L;
                long discountCentavos = (subtotalPesos >= 1000) ? (subtotalCentavos * 10 + 50) / 100 : 0;
                long totalCentavos = subtotalCentavos - discountCentavos;

                // Divide by 100.0 to turn centavos back into pesos with decimals.
                System.out.printf("Subtotal PHP %.2f Discount PHP %.2f Total PHP %.2f%n",
                        subtotalCentavos / 100.0, discountCentavos / 100.0, totalCentavos / 100.0);

                int cashPesos = getValidInt(sc, "Cash payment in whole pesos: ", 0, 1000000);
                long cashCentavos = cashPesos * 100L;

                if (cashCentavos < totalCentavos) {
                    System.out.println("Insufficient payment. Cart and stock remain unchanged.");
                    continue;
                }

                // Payment OK: remove the bought items from the store's stock.
                for (int i = 0; i < names.length; i++) stock[i] -= cart[i];

                System.out.println("RECEIPT");
                for (int i = 0; i < names.length; i++) {
                    if (cart[i] > 0) { // only show items that were actually bought
                        System.out.println(names[i] + " x " + cart[i] + " remaining stock=" + stock[i]);
                    }
                }
                System.out.printf("Paid PHP %.2f Change PHP %.2f%n",
                        cashCentavos / 100.0, (cashCentavos - totalCentavos) / 100.0);
                break; // purchase finished, leave the loop
            }
        }
    }

    // Shows every product with its number, price, store stock and how many are in the cart.
    private static void showProducts(String[] names, int[] prices, int[] stock, int[] cart) {
        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + " " + names[i] + " PHP " + prices[i]
                    + " stock=" + stock[i] + " cart=" + cart[i]);
        }
    }

    // Adds up (price x quantity) for every product in the cart.
    private static int calculateSubtotal(int[] prices, int[] cart) {
        int sum = 0;
        for (int i = 0; i < prices.length; i++) sum += prices[i] * cart[i];
        return sum;
    }

    // PROGRAM 7: WAREHOUSE STOCK TRANSFERS
    public static void runProgram7(Scanner sc) {
        System.out.println("\n--- Program 7: Warehouse Stock Transfers ---");
        final int MAX_HISTORY = 50; // the log can only hold 50 transfers
        // Each row = a warehouse, each column = a product.
        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        // Remember the starting total so we can prove no stock is lost or created.
        final int initialTotal = sumAll(stock);

        // Each history record: [source, destination, product, quantity]
        int[][] history = new int[MAX_HISTORY][4];
        int historyCount = 0; // how many records are used so far

        while (true) {
            System.out.println("1 Transfer 2 Stock 3 History 0 Exit");
            int choice = getValidInt(sc, "Choice: ", 0, 3);

            if (choice == 0) {
                break;

            } else if (choice == 1) { // TRANSFER
                if (historyCount >= MAX_HISTORY) {
                    System.out.println("Transfer rejected: history log is full (50 records max).");
                    continue;
                }

                int src = getValidInt(sc, "Source warehouse: ", 1, 3) - 1;
                int dst = getValidInt(sc, "Destination warehouse: ", 1, 3) - 1;
                int prod = getValidInt(sc, "Product: ", 1, 4) - 1;
                int qty = getValidInt(sc, "Quantity: ", 1, 1000);

                // Check the rules one by one. Only if all pass do we move the stock.
                if (src == dst) {
                    System.out.println("Transfer rejected: source and destination must be different.");
                } else if (qty > stock[src][prod]) {
                    System.out.println("Transfer rejected: insufficient source stock (available "
                            + stock[src][prod] + ").");
                } else if (stock[dst][prod] + qty > 1000) {
                    System.out.println("Transfer rejected: destination capacity (1000) exceeded.");
                } else {
                    stock[src][prod] -= qty; // take from source
                    stock[dst][prod] += qty; // give to destination
                    // Save the transfer in the history log (+1 to show human numbers).
                    history[historyCount][0] = src + 1;
                    history[historyCount][1] = dst + 1;
                    history[historyCount][2] = prod + 1;
                    history[historyCount][3] = qty;
                    historyCount++; // move to the next empty record
                    System.out.println("Transfer recorded.");
                    printConserved(stock, initialTotal);
                }

            } else if (choice == 2) { // SHOW STOCK
                int[] productTotals = new int[4];
                for (int w = 0; w < stock.length; w++) { // stock.length = number of rows (3)
                    // Build "Warehouse 1: 20 30 40 50" piece by piece.
                    StringBuilder line = new StringBuilder("Warehouse " + (w + 1) + ":");
                    for (int p = 0; p < productTotals.length; p++) {
                        line.append(' ').append(stock[w][p]);
                        productTotals[p] += stock[w][p]; // add up each product across warehouses
                    }
                    System.out.println(line);
                }
                for (int p = 0; p < productTotals.length; p++) {
                    System.out.println("Product " + (p + 1) + " total=" + productTotals[p]);
                }
                printConserved(stock, initialTotal);

            } else { // choice 3 = SHOW HISTORY
                for (int i = 0; i < historyCount; i++) {
                    System.out.println((i + 1) + " from=" + history[i][0] + " to=" + history[i][1]
                            + " product=" + history[i][2] + " quantity=" + history[i][3]);
                }
                printConserved(stock, initialTotal);
            }
        }
    }

    // Adds up every number in a 2D array.
    private static int sumAll(int[][] grid) {
        int sum = 0;
        for (int[] row : grid) {
            for (int v : row) sum += v;
        }
        return sum;
    }

    // Prints true if the total stock is the same as at the start (nothing lost or created).
    private static void printConserved(int[][] stock, int initialTotal) {
        int total = sumAll(stock);
        System.out.println("Stock conserved: " + (total == initialTotal) + " total=" + total);
    }

    // PROGRAM 8: STUDENT PERFORMANCE ANALYZER
    public static void runProgram8(Scanner sc) {
        System.out.println("\n--- Program 8: Student Performance Analyzer ---");
        final int SUBJECTS = 4;
        int n = getValidInt(sc, "Students: ", 2, 10);

        int[][] marks = new int[n][SUBJECTS];     // marks[student][subject]
        double[] average = new double[n];         // double = number with decimals
        boolean[] qualified = new boolean[n];     // true/false per student (starts false)
        int[] order = new int[n];                 // student positions, which we will sort

        for (int i = 0; i < n; i++) {
            order[i] = i; // at first, the order is just 0, 1, 2, ...
            int sum = 0;
            boolean allSubjectsPassed = true; // assume true, change to false if any mark < 60

            for (int s = 0; s < SUBJECTS; s++) {
                marks[i][s] = getValidInt(sc, "Student " + (i + 1) + " subject " + (s + 1) + ": ", 0, 100);
                sum += marks[i][s];
                if (marks[i][s] < 60) allSubjectsPassed = false;
            }

            average[i] = (double) sum / SUBJECTS;
            // Qualified = average of 75+ AND no subject below 60.
            qualified[i] = (average[i] >= 75.0) && allSubjectsPassed;
        }

        for (int i = 1; i < n; i++) {
            int key = order[i];  // the student we want to put in the right place
            int j = i - 1;
            // Shift lower-average students to the right to make room.
            while (j >= 0 && average[order[j]] < average[key] - 1e-9) {
                order[j + 1] = order[j];
                j--; // j-- means "subtract 1 from j"
            }
            order[j + 1] = key; // drop the student into the gap
        }

        // Print the ranking. Students with equal averages share the same rank.
        int rank = 1;
        for (int i = 0; i < n; i++) {
            // Math.abs = absolute value (removes the minus sign).
            // If this average differs from the previous one, the rank becomes i + 1.
            if (i > 0 && Math.abs(average[order[i]] - average[order[i - 1]]) > 1e-9) rank = i + 1;
            int idx = order[i]; // the real student number (starting from 0)
            // %d = whole number, %.2f = 2-decimal number, %s = text.
            // The ternary picks the word "Qualified" or "Not Qualified".
            System.out.printf("Rank %d Student %d Average %.2f %s%n",
                    rank, (idx + 1), average[idx],
                    qualified[idx] ? "Qualified" : "Not Qualified");
        }

        // Average for each subject (adding down a column).
        double[] subjAvg = new double[SUBJECTS];
        for (int s = 0; s < SUBJECTS; s++) {
            int sum = 0;
            for (int i = 0; i < n; i++) sum += marks[i][s];
            subjAvg[s] = (double) sum / n;
            System.out.printf("Subject %d average %.2f%n", (s + 1), subjAvg[s]);
        }

        // Find the lowest subject average.
        double minAvg = subjAvg[0];
        for (int s = 1; s < SUBJECTS; s++) {
            if (subjAvg[s] < minAvg) minAvg = subjAvg[s];
        }

        // Print every subject that matches the lowest (handles ties).
        System.out.print("Lowest average subject:");
        for (int s = 0; s < SUBJECTS; s++) {
            if (Math.abs(subjAvg[s] - minAvg) < 1e-9) System.out.print(" " + (s + 1));
        }
        System.out.println();
    }

    // PROGRAM 9: CONSECUTIVE THEATER RESERVATIONS
    public static void runProgram9(Scanner sc) {
        System.out.println("\n--- Program 9: Consecutive Theater Reservations ---");
        final int ROWS = 5;
        final int COLS = 8;
        // 0 = empty seat. Any other number = the ID of the booking that owns the seat.
        int[][] seats = new int[ROWS][COLS];
        int nextBookingId = 1; // each new booking gets the next number

        while (true) {
            System.out.println("1 Book group 2 Cancel ID 3 Display 0 Exit");
            int choice = getValidInt(sc, "Choice: ", 0, 3);

            if (choice == 0) {
                break;

            } else if (choice == 1) { // BOOK A GROUP
                int groupSize = getValidInt(sc, "Group size: ", 1, 8);
                boolean booked = false; // becomes true once we find a block of seats

                // Check row by row. "&& !booked" stops searching once we have booked.
                for (int r = 0; r < ROWS && !booked; r++) {
                    int consecutive = 0; // how many empty seats in a row we've seen so far
                    for (int c = 0; c < COLS; c++) {
                        if (seats[r][c] == 0) {
                            consecutive++; // one more empty seat in a row
                            if (consecutive == groupSize) {
                                // Found enough! Work out where the block started.
                                int first = c - groupSize + 1;
                                // Fill those seats with the booking ID.
                                for (int k = first; k <= c; k++) seats[r][k] = nextBookingId;
                                System.out.println("Booking " + nextBookingId + " row " + (r + 1)
                                        + " seats " + (first + 1) + " to " + (c + 1));
                                nextBookingId++;
                                booked = true;
                                break; // stop checking this row
                            }
                        } else {
                            consecutive = 0; // a taken seat breaks the streak, start counting again
                        }
                    }
                }

                if (!booked) {
                    System.out.println("Booking failed: no contiguous block of " + groupSize + " seats available.");
                }
                displayTheaterSeats(seats);

            } else if (choice == 2) { // CANCEL A BOOKING
                int id = getValidInt(sc, "Booking ID: ", 1, 10000);
                int cancelled = 0; // counts how many seats we freed

                // Look at every seat. If it belongs to this ID, make it empty again.
                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (seats[r][c] == id) {
                            seats[r][c] = 0;
                            cancelled++;
                        }
                    }
                }

                if (cancelled > 0) {
                    System.out.println("Cancelled seats: " + cancelled);
                } else {
                    System.out.println("Cancellation rejected: Booking ID " + id + " not found or already cancelled.");
                }
                displayTheaterSeats(seats);

            } else { // choice 3 = DISPLAY
                displayTheaterSeats(seats);
            }
        }
    }

    // Shows the theater grid and how many seats are still empty.
    private static void displayTheaterSeats(int[][] seats) {
        printMatrix(seats);
        System.out.println("Available seats: " + countZeros(seats));
    }

    // PROGRAM 10: WEEKLY INVENTORY AND LOST SALES
    public static void runProgram10(Scanner sc) {
        System.out.println("\n--- Program 10: Weekly Inventory and Lost Sales ---");
        final int PRODUCTS = 3;
        final int DAYS = 7;

        int[] openingStock = {10, 15, 20}; // stock at the very start (never changes)
        int[] stock = {10, 15, 20};        // current stock (changes every day)
        int[] reorder = {5, 5, 5};         // "low stock" warning level
        int[] price = {100, 50, 25};

        // Tables of [product][day]: each stores one fact for every product on every day.
        int[][] received = new int[PRODUCTS][DAYS]; // deliveries received
        int[][] demand = new int[PRODUCTS][DAYS];   // how many customers wanted
        int[][] sold = new int[PRODUCTS][DAYS];     // how many we actually sold
        int[][] lost = new int[PRODUCTS][DAYS];     // wanted but we had none left (lost sales)
        int[][] closing = new int[PRODUCTS][DAYS];  // stock left at end of day

        for (int d = 0; d < DAYS; d++) {
            for (int p = 0; p < PRODUCTS; p++) {
                System.out.println("Day " + (d + 1) + " product " + (p + 1));
                received[p][d] = getValidInt(sc, "Delivery: ", 0, 1000);
                demand[p][d] = getValidInt(sc, "Demand: ", 0, 1000);

                // What we can sell = yesterday's stock + today's delivery.
                int available = stock[p] + received[p][d];
                // Math.min gives the smaller number: we can't sell more than we have.
                int actualSold = Math.min(demand[p][d], available);

                sold[p][d] = actualSold;
                lost[p][d] = demand[p][d] - actualSold; // customers we could not serve
                closing[p][d] = available - actualSold;
                stock[p] = closing[p][d]; // today's closing stock = tomorrow's starting stock

                System.out.println("Sold=" + sold[p][d] + " Lost=" + lost[p][d] + " Closing=" + closing[p][d]);
            }
        }

        // Weekly summary for each product.
        for (int p = 0; p < PRODUCTS; p++) {
            int totalRec = 0;
            int totalSold = 0;
            int totalLost = 0;

            for (int d = 0; d < DAYS; d++) {
                totalRec += received[p][d];
                totalSold += sold[p][d];
                totalLost += lost[p][d];
            }

            int revenue = totalSold * price[p];
            // Math check: opening + received - sold must equal the final stock.
            boolean balanced = (openingStock[p] + totalRec - totalSold == stock[p])
                    && (stock[p] == closing[p][DAYS - 1]); // DAYS - 1 = the last day

            System.out.println("Product " + (p + 1) + " sold=" + totalSold + " lost=" + totalLost
                    + " revenue PHP " + revenue + " final=" + stock[p] + " balanced=" + balanced);
            if (stock[p] <= reorder[p]) {
                System.out.println("LOW STOCK product " + (p + 1));
            }
        }
    }
}
