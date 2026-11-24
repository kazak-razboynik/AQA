package practice_3;

public class Person {
    // поля
    private String firstName;
    private String lastName;
    private final String ssn;

    // конструтор
    Person(String newFirstName, String newLastName, String newSSN){
        this.firstName = newFirstName;
        this.lastName = newLastName;
        this.ssn = newSSN;
    }

    // геттеры
    public String getFirstName(){
        return this.firstName;
    }
    public String getLastName(){
        return this.lastName;
    }
    public String getSSN(){
        return this.ssn;
    }

    // сеттеры для ФИО
    public void setFirstName(String newFirstName){
        this.firstName = newFirstName;
    }
    public void setLastName(String newLastName){
        this.lastName = newLastName;
    }

    // метод выводящий общее инфо
    public void printPersonInfo() {
        System.out.println("Имя: " + firstName + ", Фамилия: " + lastName + ", SSN: " + ssn);
    }
}
