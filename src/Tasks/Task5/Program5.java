package Tasks.Task5;

import java.io.*;
import java.util.*;

public class Program5 {
    private static List<Employee> employees = new ArrayList<>();
    private static final String FILE = "employees.dat";

    public static void main(String[] args) throws Exception {
        load();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Добавить\n2. Редактировать\n3. Удалить\n4. Поиск\n5. Вывод\n6. Сохранить\n0. Выход");
            int choice = sc.nextInt(); sc.nextLine();
            switch (choice) {
                case 1 -> add(sc);
                case 2 -> edit(sc);
                case 3 -> delete(sc);
                case 4 -> search(sc);
                case 5 -> print(sc);
                case 6 -> save();
                case 0 -> { save(); return; }
            }
        }
    }

    private static void add(Scanner sc) {
        System.out.print("Фамилия: "); String s = sc.nextLine();
        System.out.print("Возраст: "); int a = sc.nextInt(); sc.nextLine();
        employees.add(new Employee(s, a));
    }

    private static void edit(Scanner sc) {
        System.out.print("Введите фамилию для редактирования: ");
        String s = sc.nextLine();
        for (Employee e : employees) {
            if (e.surname.equalsIgnoreCase(s)) {
                System.out.print("Новая фамилия: "); e.surname = sc.nextLine();
                System.out.print("Новый возраст: "); e.age = sc.nextInt(); sc.nextLine();
                return;
            }
        }
    }

    private static void delete(Scanner sc) {
        System.out.print("Введите фамилию для удаления: ");
        String s = sc.nextLine();
        employees.removeIf(e -> e.surname.equalsIgnoreCase(s));
    }

    private static void search(Scanner sc) {
        System.out.print("Введите фамилию для поиска: ");
        String s = sc.nextLine();
        employees.stream().filter(e -> e.surname.equalsIgnoreCase(s)).forEach(System.out::println);
    }

    private static void print(Scanner sc) {
        System.out.print("Введите букву для фильтрации: ");
        String letter = sc.nextLine();
        employees.stream().filter(e -> e.surname.startsWith(letter)).forEach(System.out::println);
    }

    private static void save() throws Exception {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(employees);
        }
    }

    private static void load() throws Exception {
        File f = new File(FILE);
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            employees = (List<Employee>) ois.readObject();
        }
    }
}
