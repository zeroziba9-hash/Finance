import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Finance_Part5_ViewAll {

    public static void run(Scanner sc) {
        ArrayList<String> records = Finance_Part4_Load.loadRecords();

        // 파일이 없거나 비어있으면 안내
        File file = new File("finance.txt");
        if (!file.exists() || records.isEmpty()) {
            System.out.println("\n저장된 내역이 없습니다.");
            System.out.println("엔터를 누르면 메뉴로 돌아갑니다...");
            sc.nextLine();
            return;
        }

        System.out.println("\n=== 전체 내역 ===");
        System.out.println("번호 | 날짜       | 구분 | 분류     | 금액      | 메모");
        System.out.println("----------------------------------------------------------");

        int totalIncome = 0;
        int totalExpense = 0;

        for (int i = 0; i < records.size(); i++) {
            String line = records.get(i);
            String[] parts = line.split("\\|");

            // 안전장치: 형식이 이상한 줄은 스킵
            if (parts.length < 5) continue;

            String date = parts[0];
            String type = parts[1];      // 수입/지출
            String category = parts[2];
            int amount;

            try {
                amount = Integer.parseInt(parts[3]);
            } catch (NumberFormatException e) {
                continue; // 금액이 숫자 아니면 스킵
            }

            String memo = parts[4];

            if (type.equals("수입")) totalIncome += amount;
            else if (type.equals("지출")) totalExpense += amount;

            String amountStr = String.format("%,d", amount);

            System.out.printf("%-4d | %-10s | %-2s | %-6s | %-8s | %s%n",
                    (i + 1), date, type, category, amountStr, memo);
        }

        System.out.println("----------------------------------------------------------");
        System.out.println("총 수입: " + String.format("%,d", totalIncome) + "원");
        System.out.println("총 지출: " + String.format("%,d", totalExpense) + "원");
        System.out.println("잔액: " + String.format("%,d", (totalIncome - totalExpense)) + "원");

        System.out.println("\n엔터를 누르면 메뉴로 돌아갑니다...");
        sc.nextLine();
    }
}
