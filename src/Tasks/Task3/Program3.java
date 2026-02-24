package Tasks.Task3;


import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

public class Program3
{
    public static void main(String[] args) throws IOException
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите путь к новому файлу: ");
        String path = sc.nextLine();

        System.out.print("Введите массив чисел через пробел: ");
        String[] parts = sc.nextLine().split(" ");
        int[] arr = Arrays.stream(parts).mapToInt(Integer::parseInt).toArray();

        try (PrintWriter pw = new PrintWriter(path)) {
            pw.println(Arrays.toString(arr));
            pw.println(Arrays.toString(Arrays.stream(arr).filter(x -> x % 2 == 0).toArray()));
            pw.println(Arrays.toString(Arrays.stream(arr).filter(x -> x % 2 != 0).toArray()));
            int[] reversed = new int[arr.length];
            for (int i = 0; i < arr.length; i++) reversed[i] = arr[arr.length - 1 - i];
            pw.println(Arrays.toString(reversed));
        }
        System.out.println("Файл успешно создан: " + path);
    }
}
