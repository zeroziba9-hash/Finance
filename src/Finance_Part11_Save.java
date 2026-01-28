import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Finance_Part11_Save {

    // records 내용을 finance.txt 파일에 저장
    public static void saveRecords(ArrayList<String> records) {
        try (FileWriter fw = new FileWriter("finance.txt")) {

            for (String record : records) {
                fw.write(record + "\n");
            }

        } catch (IOException e) {
            System.out.println("파일 저장 중 오류가 발생했습니다.");
        }
    }
}
