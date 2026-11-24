package practice_3;

import practice_2.Book;

public class Main {
    public static void main(String[] args){

        // Company

        Company dariusAmodei = new Company(1, "Darius Amodei");
        Company alanBalgan = new Company(2, "Alan Balgan");
        Company liXui = new Company(3, "Li Xui");

        Company.setCompanyName("Gooooogole");
        Company.printCompanyName();

        // MathConstants

        MathConstants.calculateCircleArea(13.312);
        MathConstants.calculateCircumference (22.231);
        MathConstants.calculateExponentialGrowth(31.123, 33.2, 12.02);

        // Library

        LibraryTest.printBookInfo();

        // University

        University AdamPol = new University(1, "Adam Pol");
        University LolaBagirova = new University(2, "Lola Bagirova");
        University AaronYegovich = new University(3, "Aaron Yegovich");

        University.changeUniversityName("MIT");

        AdamPol.printStudentInfo();
        LolaBagirova.printStudentInfo();
        AaronYegovich.printStudentInfo();

        // GameSettings

        GameSettings catInBoots = new GameSettings("Кот в сапогах", 1, 4);
        GameSettings catDog = new GameSettings("Котопес", 4, 10);

        GameSettings.setMaxPlayers(20);

        catInBoots.addPlayer();
        catDog.addPlayer();
        catDog.addPlayer();

        catInBoots.printGameStatus();
        catDog.printGameStatus();

        // Person

        Person carlG = new Person("Карл", "Грин", "127-129-89");
        Person liliO = new Person("Лили", "О'Коннел", "146-987-90");
        Person jackD = new Person("Джек", "Ди", "133-543-55");

        carlG.setFirstName("Карлос");

        carlG.printPersonInfo();
        liliO.printPersonInfo();
        jackD.printPersonInfo();
    }
}
