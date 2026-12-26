package com.capgemini.training.controlflow.level1;

/**
 * Level 1, practice 7: SpringSeason.
 */
public class SpringSeason {
    public static void main(String[] args) {
        // Read month and day from command-line arguments.
        if (args.length != 2) { System.out.println("Usage: SpringSeason month day"); return; }
        int month = Integer.parseInt(args[0]), day = Integer.parseInt(args[1]);
        if (month < 1 || month > 12 || day < 1 || day > java.time.Month.of(month).maxLength()) {
            System.out.println("Invalid date"); return;
        }
        // Spring includes March 20 through June 20.
        boolean spring = (month == 3 && day >= 20) || month == 4 || month == 5 || (month == 6 && day <= 20);
        System.out.println(spring ? "Its a Spring Season" : "Not a Spring Season");
    }
}
