import java.io.*;
import java.nio.charset.Charset;
import java.util.*;

public class CycleReader extends Reader {

    private final List<String> messages = new ArrayList<>();
    private int messageIdx = 0;
    private int charIdx = 0;
    private boolean isClosed = false;

    public CycleReader(InputStream inputStream) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8")));

        String line;
        while ((line = reader.readLine()) != null) {
            messages.add(line + "\n" /*перенос*/);
        }

        reader.close();

        if (messages.isEmpty()) {
            throw new IllegalArgumentException("Файл пуст"); //если ничего не прочитали
        }
    }



    @Override
    public int read(char[] chars, int off, int len) {
        if (isClosed) return -1;

        int count = 0;

        while (count < len) { //читаем пока не прочитаем нужное кол-во
            String current = messages.get(messageIdx); //достали из списка строку индекса messageIdx

            chars[off + count] = current.charAt(charIdx);
            count++;
            charIdx++;

            if (charIdx >= current.length()) {
                charIdx = 0;
                messageIdx = (messageIdx + 1) % messages.size(); // для цикла
            }
        }

        return count;
    }


    @Override
    public void close() {
        isClosed = true;
    }
}
