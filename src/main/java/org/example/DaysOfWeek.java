package org.example;

import java.time.DayOfWeek;
import java.util.Arrays;
import java.util.Locale;

public enum DaysOfWeek {
    MONDAY("Monday"),
    TUESDAY("Tuesday"),
    WEDNESDAY("Wednesday"),
    THURSDAY("Thursday"),
    FRIDAY("Friday"),
    SATURDAY("Saturday"),
    SUNDAY("Sunday");

    private final String value;


    DaysOfWeek(String value){
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public String getWeekdayOrWeekend(DaysOfWeek daysOfWeek){
        String dayToSearch = daysOfWeek.getValue();
        System.out.println(dayToSearch);
        String[] weekdays = {"monday", "tuesday","wednesday","thursday","friday"};
        if(Arrays.asList(weekdays).contains(dayToSearch.toLowerCase())){
            return "Weekday";
        }

        return "Wochenende";

    }
}
