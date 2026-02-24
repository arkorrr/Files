package Tasks.Task2;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class Program2
{
    public static void main(String[] args) throws IOException
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите путь к файлу: ");
        String path = sc.nextLine();

        List<String> lines = Files.readAllLines(Paths.get(path));
        String longest = "";
        for (String line : lines) {
            if (line.length() > longest.length()) {
                longest = line;
            }
        }
        System.out.println("Самая длинная строка: " + longest);
        System.out.println("Её длина: " + longest.length());
    }
}
