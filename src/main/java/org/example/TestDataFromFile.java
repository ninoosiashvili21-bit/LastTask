package org.example;

public class TestDataFromFile {
    public void printNamesStartingWithVowels() {
        String[] names = {"ანა", "გიორგი", "ირაკლი", "ნინო", "ნიკა", "მარიამ", "ელენე", "უჩა"};

        for (int i = 0; i < names.length; i++) {
            char first = names[i].charAt(0);

            if (first == 'ა' || first == 'ე' || first == 'ი' || first == 'ო' || first == 'უ') {
                System.out.println(names[i]);
            }
        }
    }
}