package Tasks.Task1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program1
{
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите путь к первому файлу: ");
        String path1 = sc.nextLine();
        System.out.print("Введите путь ко второму файлу: ");
        String path2 = sc.nextLine();

        List<String> file1 = readFile(path1);
        List<String> file2 = readFile(path2);



        int max = Math.max(file1.size(), file2.size());
        for (int i = 0; i < max; i++)
        {
            String s1 = i < file1.size() ? file1.get(i) : "";
            String s2 = i < file2.size() ? file2.get(i) : "";
            if (!s1.equals(s2))
            {
                System.out.println("Файл1: " + s1);
                System.out.println("Файл2: " + s2);
            }
        }
    }

    private static List<String> readFile(String path) throws IOException
    {
        return new ArrayList<>(Files.readAllLines(Paths.get(path)));
    }
}
