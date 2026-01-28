import java.util.Scanner;

public class Finance_Part1_Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 나의 가계부 ===");
            System.out.println("1. 수입 기록");
            System.out.println("2. 지출 기록");
            System.out.println("3. 전체 내역");
            System.out.println("4. 이번 달 통계");
            System.out.println("5. 내역 삭제");
            System.out.println("6. 종료");
            System.out.print("선택: ");

            String input = sc.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice == 1) {
                    Finance_Part2_Income.run(sc);
                } else if (choice == 2) {
                    Finance_Part3_Expend.run(sc);
                } else if (choice == 3) {
                    Finance_Part5_ViewAll.run(sc);
                } else if (choice == 4) {
                    Finance_Part6_MonthStats.run(sc);
                } else if (choice == 5) {
                    Finance_Part7_Delete.run(sc);
                } else if (choice == 6) {
                    System.out.println("종료");
                    break;
                } else {
                    System.out.println("1~6 사이 숫자를 입력하세요.");
                }

            } catch (NumberFormatException e) {
                System.out.println("숫자만 입력하세요.");
            }
        }

        sc.close();
    }
}
