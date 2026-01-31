package org.example;

import java.util.Random;

public class GeorgianNameGenerator {
    private String[] names = {"მარიამ", "ნინო", "ანა", "გიორგი"};
    private String[] surNames = {"ფილფანი", "ოსიაშვილი", "ყურუა", "აფციაური"};
    private Random random = new Random();

    public String getRandomName() {
        String name = names[random.nextInt(names.length)];
        String surname = surNames[random.nextInt(surNames.length)];
        return name + " " + surname;
    }
}