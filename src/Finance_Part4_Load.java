import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Finance_Part4_Load {

    public static ArrayList<String> loadRecords() {
        ArrayList<String> records = new ArrayList<>();

        File file = new File("finance.txt");
        if (!file.exists()) {
            return records;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    records.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("파일 읽기 실패!");
        }

        return records;
    }
}
