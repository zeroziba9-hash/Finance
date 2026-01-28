import java.util.ArrayList;
import java.util.Scanner;

public class Finance_Part7_Delete {

    public static void run(Scanner sc) {
        ArrayList<String> record = Finance_Part4_Load.loadRecords();

        if (record.isEmpty()) {
            System.out.println("\n저장된 내역이 없습니다.");
            System.out.println("엔터를 누르면 메뉴로 돌아갑니다.");
            sc.nextLine();
            return;
        }

        // 전체 내역 출력
        System.out.println("\n=== 전체 내역 ===");
        for (int i = 0; i < record.size(); i++) {
            String[] parts = record.get(i).split("\\|");
            if (parts.length < 5) continue;

            String date = parts[0];
            String type = parts[1];
            String category = parts[2];

            int amount;
            try {
                amount = Integer.parseInt(parts[3]);
            } catch (NumberFormatException e) {
                continue;
            }

            String memo = parts[4];
            System.out.printf("%d | %s | %s | %s | %,d원 | %s%n",
                    (i + 1), date, type, category, amount, memo);
        }

        // 삭제 번호 입력 받기 (검증 포함)
        int targetIndex = -1;
        while (true) {
            System.out.print("\n삭제할 번호(취소: 0): ");
            String input = sc.nextLine().trim();

            int num;
            try {
                num = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("숫자만 입력해주세요.");
                continue;
            }

            if (num == 0) {
                System.out.println("삭제를 취소했습니다. 엔터를 누르면 메뉴로 돌아갑니다.");
                sc.nextLine();
                return;
            }

            if (num < 1 || num > record.size()) {
                System.out.println("범위를 벗어났습니다. 1 ~ " + record.size() + " 사이로 입력해주세요.");
                continue;
            }

            targetIndex = num - 1;
            break;
        }

        // 삭제 확인(선택)
        System.out.println("\n삭제할 내역: " + record.get(targetIndex));
        System.out.print("정말 삭제할까요? (y/n): ");
        String yn = sc.nextLine().trim();
        if (!yn.equalsIgnoreCase("y")) {
            System.out.println("삭제를 취소했습니다. 엔터를 누르면 메뉴로 돌아갑니다.");
            sc.nextLine();
            return;
        }

        // 삭제 + 저장
        record.remove(targetIndex);
        Finance_Part11_Save.saveRecords(record);

        System.out.println("삭제 완료!");
        System.out.println("엔터를 누르면 메뉴로 돌아갑니다.");
        sc.nextLine();

    }
}
