package com.imagine.machines.imcomponents.swing;

import java.util.*;
import java.time.*;

class IMDatePicker {
    private int[][] getDays(int month, int year) {
        Calendar FDOMC = Calendar.getInstance();
        FDOMC.set(Calendar.YEAR, year);
        FDOMC.set(Calendar.MONTH, month - 1);
        FDOMC.set(Calendar.DAY_OF_MONTH, 1);
        int DOWOFDOM = FDOMC.get(Calendar.DAY_OF_WEEK); // Day of the week (1=Sunday, 7=Saturday)

        YearMonth yearMonth = YearMonth.of(year, month);
        int NODIM = yearMonth.lengthOfMonth(); // Number of days in the month

        // Calculate the number of rows needed
        int totalCells = DOWOFDOM - 1 + NODIM; // Days of week padding + number of days
        int rows = (int) Math.ceil(totalCells / 7.0); // Calculate rows needed
        int[][] days = new int[rows][7];

        int day = 1;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < 7; c++) {
                if (r == 0 && c < DOWOFDOM - 1) {
                    // Skip cells before the first day of the month
                    days[r][c] = 0;
                } else if (day <= NODIM) {
                    // Assign day numbers
                    days[r][c] = day++;
                }
            }
        }
        return days;
    }

    public static void main(String gg[]) {
        int month = Integer.parseInt(gg[0]);
        int year = Integer.parseInt(gg[1]);

        IMDatePicker imdp = new IMDatePicker();
        int[][] days = imdp.getDays(month, year);

        for (int r = 0; r < days.length; r++) {
            for (int c = 0; c < days[r].length; c++) {
                if (days[r][c] == 0) {
                    System.out.print("   "); // Empty space for padding
                } else {
                    System.out.printf("%2d ", days[r][c]);
                }
            }
            System.out.println(); // Move to the next line
        }
    }
}
