package practice_3;

public class Company {
    // поля
    static String companyName;
    final int employeeID;
    String employeeName;

    // конструктор
    Company(int newEmployeeID, String newEmployeeName){
        this.employeeID = newEmployeeID;
        this.employeeName = newEmployeeName;
    }

    // метод который пишет название компании
    static void printCompanyName(){
        System.out.println("Название компании: " + companyName);
    }

    // геттер и сеттер employeeName
    public String getEmployeeName(){
        return employeeName;
    }

    public void setEmployeeName(String newEmployeeName){
        this.employeeName = newEmployeeName;
    }

    // сеттер companyName
    public static void setCompanyName(String newCompanyName){
        companyName = newCompanyName;
    }


}
