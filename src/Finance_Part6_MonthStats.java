import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Finance_Part6_MonthStats {
    public static void run (Scanner sc) {
        ArrayList<String> records = Finance_Part4_Load.loadRecords();

        if (records.isEmpty()) {
            System.out.println("\n 저장된 내역이 없습니다.");
            System.out.println("엔터를 누르면 메뉴로 돌아갑니다.");
            sc.nextLine();
            return;
        }

        LocalDate today = LocalDate.now();
        int currentYear = today.getYear();
        int currentMonth = today.getMonthValue();


        //수입 합계(급여,용돈,기타)
        int incomeSalary = 0;
        int incomeAllowance = 0;
        int incomeEtc = 0;


        //지출 합계(식비,교통비,쇼핑,기타)
        int expenseFood = 0;
        int expenseTransport = 0;
        int expenseShopping = 0;
        int expenseEtc = 0;


        for (String line : records) {
            String[] parts = line.split("\\|");
            if (parts.length < 5) continue;

            LocalDate date;
            try {
                date = LocalDate.parse(parts[0]);
            } catch (Exception e) {
                continue;
            }

            if (date.getYear() != currentYear || date.getMonthValue() != currentMonth) {
                continue;
            }

            String type = parts[1];
            String category = parts[2];

            int amount;
            try {
                amount = Integer.parseInt(parts[3]);
            } catch (NumberFormatException e) {
                continue;
            }

            if (type.equals("수입")) {
                if (category.equals("급여")) incomeSalary += amount;
                else if (category.equals("용돈")) incomeAllowance += amount;
                else incomeEtc += amount;
            }

            else if (type.equals("지출")) {
                if (category.equals("식비")) expenseFood += amount;
                else if (category.equals("교통비")) expenseTransport += amount;
                else if (category.equals("쇼핑")) expenseShopping += amount;
                else expenseEtc += amount;
            }
        }

        int incomeTotal = incomeSalary + incomeAllowance + incomeEtc;
        int expenseTotal = expenseFood + expenseTransport +  expenseShopping + expenseEtc;
        int balance = incomeTotal + expenseTotal;

        System.out.println("\n===" + currentYear + "년 " + currentMonth + "월 통계 ===\n " );

        System.out.println("=== 수입 내역 : ===");
        System.out.println("  급여 : " + String.format("%,d", incomeSalary));
        System.out.println("  용돈 : " + String.format("%,d", incomeAllowance));
        System.out.println("  기타 : " + String.format("%,d", incomeEtc));
        System.out.println("  합계 : " + String.format("%,d", incomeTotal));

        System.out.println("=== 지출 내역: ===");
        System.out.println("  식비 : " + String.format("%,d", expenseFood));
        System.out.println("  교통비 : " + String.format("%,d", expenseTransport));
        System.out.println("  쇼핑 : " + String.format("%,d", expenseShopping));
        System.out.println("  기타 : " + String.format("%,d", expenseEtc));
        System.out.println("  합계 : " + String.format("%,d", expenseTotal));

        System.out.println("잔액: " + String.format("%,d", balance) + "원");
        sc.nextLine();


    }
}
