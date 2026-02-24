package Tasks.Task5;

import java.io.Serializable;

public class Employee implements Serializable {
    String surname;
    int age;

    Employee(String surname, int age) {
        this.surname = surname;
        this.age = age;
    }

    @Override
    public String toString() {
        return surname + " (" + age + ")";
    }
}