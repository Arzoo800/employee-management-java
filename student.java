class Student {
    String name;
    int age;

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class DetailedStudent extends Student {
    String rollNumber;
    String department;

    void displayDetails() {
        super.displayDetails();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

public class Main {
    public static void main(String[] args) {
        DetailedStudent s = new DetailedStudent();
        s.name = "Arzoo";
        s.age = 20;
        s.rollNumber = "IT101";
        s.department = "IT";

        s.displayDetails();
    }
}