package org.example;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Arrays;

public class SchoolSchedule {
    Map<String, List<String>> schedule = new HashMap<>();

    public SchoolSchedule() {

        schedule.put("ორშაბათი", Arrays.asList("მათემატიკა", "ქართული", "ინგლისური" , "ბიოლოგია"));
        schedule.put("ოთხშაბათი", Arrays.asList("ქიმია", "ისტორია" , "ინგლისური"));
        schedule.put("ხუთშაბათი", Arrays.asList("მათემატიკა", "ქართული"));
        schedule.put("პარასკევი", Arrays.asList( "ქართული", "ინგლისური" , "ბიოლოგია"));


    }

    public void printScheduleForDay(String day) {

        if (schedule.containsKey(day)) {
            System.out.println(day + ": " + schedule.get(day));
        } else {
            System.out.println("არ იძებნება ");
        }
    }
}

