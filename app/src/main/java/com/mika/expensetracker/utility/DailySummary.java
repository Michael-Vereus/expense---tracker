package com.mika.expensetracker.utility;

public class DailySummary {
    public final String dayLabel; // e.g. "Mon", "Tue"
    public final int total;

    public DailySummary(String dayLabel, int total) {
        this.dayLabel = dayLabel;
        this.total = total;
    }
}
