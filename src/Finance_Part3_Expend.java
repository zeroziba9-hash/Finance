import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

public class Finance_Part3_Expend {

    public static void run(Scanner sc) {
        System.out.println("\n=== 지출 기록 ===");

        String date = LocalDate.now().toString();

        System.out.print("분류 (식비/교통비/쇼핑/기타): ");
        String category = sc.nextLine();

        int amount;
        System.out.print("금액: ");
        try {
            amount = Integer.parseInt(sc.nextLine());
            if (amount <= 0) {
                System.out.println("금액은 0보다 커야 합니다.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("숫자만 입력해주세요.");
            return;
        }

        System.out.print("메모 (선택): ");
        String memo = sc.nextLine();

        String record = date + "|지출|" + category + "|" + amount + "|" + memo;

        try (FileWriter writer = new FileWriter("finance.txt", true)) {
            writer.write(record + "\n");
            System.out.println("지출이 기록되었습니다!");
        } catch (IOException e) {
            System.out.println("파일 저장 실패!");
        }

        System.out.println("엔터를 누르면 메뉴로 돌아갑니다...");
        sc.nextLine();
    }
}
