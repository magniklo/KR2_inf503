import java.io.*;
import java.nio.charset.Charset;
import java.util.Scanner;

public class TestCycleReader {

    private static int counter = 0;

    public static void main(String[] args) {

        try (
                InputStream is = new FileInputStream("examples.txt");
                CycleReader reader = new CycleReader(is);
                BufferedReader bufferedReader = new BufferedReader(reader);
                FileWriter logWriter = new FileWriter("log.txt", true);
        ) {

            Scanner scanner = new Scanner(System.in);
            String line;

            while (true) {
                line = bufferedReader.readLine();

                if (line == null) break;

                System.out.println(line);
                logWriter.write(line + "\n");
                logWriter.flush();

                counter += line.length();

                System.out.println("продолжить или завершить?");
                String answer = scanner.nextLine();

                if (answer.equals("завершить")) {
                    break;
                }

                else if (!answer.equals("продолжить")) {
                    System.out.println("Вы указали неправильный ответ. Попробуйте еще раз");
                    while (!scanner.nextLine().equals("продолжить")){System.out.println("Вы указали неправильный ответ. Попробуйте еще раз");}
                }
            }

            reader.close();

            //статистика
            try (OutputStreamWriter statWriter = new OutputStreamWriter(new FileOutputStream("stat.txt"), Charset.forName("cp1251"))) {
                writeStat(statWriter);
                statWriter.flush();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void writeStat(Writer writer) throws IOException {
        writer.write("Статистика:\n");
        writer.write("Количество символов: " + counter + "\n");
    }
}
