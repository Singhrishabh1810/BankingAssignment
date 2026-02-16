package banking;

import java.util.*;

public class Mains {

    static List<LogEntry> logs = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1. Add Log");
            System.out.println("2. Get Logs by Account");
            System.out.println("3. Get Recent Logs");
            System.out.println("4. Detect Suspicious");
            System.out.println("5. Search by Action");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addLog(sc);
                    break;

                case 2:
                    getLogsByAccount(sc);
                    break;

                case 3:
                    getRecentLogs(sc);
                    break;

                case 4:
                    detectSuspicious();
                    break;

                case 5:
                    searchByAction(sc);
                    break;

                case 6:
                    return;
            }
        }
    }

    static void addLog(Scanner sc) {

        System.out.print("Account: ");
        String acc = sc.next();

        System.out.print("Action: ");
        ActionType action =
                ActionType.valueOf(sc.next());

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        System.out.print("Status (SUCCESS/FAILED): ");
        String status = sc.next();

        logs.add(new LogEntry(acc, action, amt, status));
        System.out.println("Log Added!");
    }

    static void getLogsByAccount(Scanner sc) {

        System.out.print("Account: ");
        String acc = sc.next();

        for (LogEntry log : logs) {
            if (log.getAccountNumber().equals(acc)) {
                System.out.println(log);
            }
        }
    }

    static void getRecentLogs(Scanner sc) {

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = logs.size() - 1;
             i >= 0 && n-- > 0;
             i--) {

            System.out.println(logs.get(i));
        }
    }

    static void detectSuspicious() {

        for (LogEntry log : logs) {

           
            if (log.getActionType() == ActionType.WITHDRAW
                    && log.getAmount() > 50000) {

                System.out.println("Suspicious: " + log);
            }

           
            int count = 0;

            for (int i = logs.size() - 1;
                 i >= 0 && i >= logs.size() - 5;
                 i--) {

                if (logs.get(i).getActionType()
                        == ActionType.FAILED_LOGIN) {
                    count++;
                }
            }

            if (count > 3) {
                System.out.println("Suspicious: " + log);
            }
        }
    }

    static void searchByAction(Scanner sc) {

        System.out.print("Action: ");
        ActionType type =
                ActionType.valueOf(sc.next());

        for (LogEntry log : logs) {
            if (log.getActionType() == type) {
                System.out.println(log);
            }
        }
    }
}
