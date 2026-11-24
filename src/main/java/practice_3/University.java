package practice_3;

public class University {
    // поля
    static String universityName;
    final int studentID;
    String studentName;

    // конструктор
    University(int newStudentID, String newStudentName){
        this.studentID = newStudentID;
        this.studentName = newStudentName;
    }

    // метод смены названия университета
    static void changeUniversityName(String newUniversityName){
        universityName = newUniversityName;
    }

    // геттер
    public String getUniversityName(){
        return universityName;
    }

    // метод выводящий инфо о студенте и его университете
    public void printStudentInfo(){
        System.out.println("Имя: " +  studentName);
        System.out.println("ID: " + studentID);
        System.out.println("Университет: " + universityName);
    }
}
