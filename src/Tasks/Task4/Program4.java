package Tasks.Task4;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Program4
{
    public static void main(String[] args) throws IOException
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите путь к файлу: ");
        String path = sc.nextLine();

        System.out.print("Введите список запрещённых слов через пробел: ");
        String[] forbidden = sc.nextLine().split(" ");

        List<String> lines = Files.readAllLines(Paths.get(path));
        Map<String, Integer> report = new HashMap<>();

        for (int i = 0; i < lines.size(); i++) {
            for (String word : forbidden) {
                String replacement = "*".repeat(word.length());
                int count = lines.get(i).split(word, -1).length - 1;
                if (count > 0) {
                    report.put(word, report.getOrDefault(word, 0) + count);
                    lines.set(i, lines.get(i).replaceAll(word, replacement));
                }
            }
        }

        Files.write(Paths.get(path), lines);

        System.out.println("Отчёт:");
        for (Map.Entry<String, Integer> e : report.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }
    }
}
