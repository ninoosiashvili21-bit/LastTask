package org.example;


import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        SchoolSchedule school = new SchoolSchedule();

        school.printScheduleForDay("ორშაბათი");
        school.printScheduleForDay("სამშაბათი");
        school.printScheduleForDay("ოთხშაბათი");
        school.printScheduleForDay("ხუთშაბათი");
        school.printScheduleForDay("პარასკევი");


        GeorgianNameGenerator nameGen = new GeorgianNameGenerator();
        System.out.println("შემთხვევითი სახელი: " + nameGen.getRandomName());


        GradeStats stats = new GradeStats(new int[]{80, 91, 95, 88, 100});
        stats.printStats();


        EmailValidator validator = new EmailValidator();
        System.out.println("Valid? " + validator.isValid("test@example.com!"));
        System.out.println("Valid? " + validator.isValid("testexample.com"));


                RemoveNonGeorgianChars obj = new RemoveNonGeorgianChars();

                String text = "გამარჯობა@23Hello4ჯ";
                String result = obj.removeNonGeorgianChars(text);

                System.out.println("Georgian only: " + result);



                TestDataFromFile test = new TestDataFromFile();
                test.printNamesStartingWithVowels();

                Student[] students = new Student[3];
                students[0] = new Student("ნიკა", 85);
                students[1] = new Student("ანა", 95);
                students[2] = new Student("ნინო", 100);

                StudentSorter sorter = new StudentSorter();
                sorter.sortByScore(students);
                sorter.print(students);
            }
        }



