import java.util.Random;
import java.util.Scanner;

@Deprecated
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        double balance = 100;
        double bet;
        double payout;
        String[] row;
        System.out.println("============================================");
        System.out.println("      WELCOME TO JAVA SLOTS!!! 🎰🎰🎰");
        System.out.println("         Symbols: 🍆⭐🌟🔔🍋🍉🍒");
        System.out.println("============================================");
        while(balance>=1){
            System.out.printf("Current Balance: £%.2f\n", balance);
            System.out.print("Place Your Bet Amount: ");
            bet=scanner.nextDouble();
            if (bet>balance){
                System.out.println("Insufficient Funds.");
                continue;
            }
            else if (bet<=0){
                System.out.println("Cannot Bet a negative amount");
                continue;
            }
            else {
                balance-=bet;

            }
            Random random = new Random();
            String[] emoji={"🍆","⭐","🌟","🔔","🍋","🍉","🍒"};
            for (int i = 0; i < random.nextInt(10,70); i++) {
                int v1=random.nextInt(emoji.length);
                int v2=random.nextInt(emoji.length);
                int v3=random.nextInt(emoji.length);
                System.out.printf("\rSpinning... %s %s %s",emoji[v1],emoji[v2],emoji[v3]);
                //noinspection BusyWait
                Thread.sleep(100);
                /*System.out.print("\rSpinning... ⭐🌟🍋");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍉🍉🍉");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆🔔🍋");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍋🍋🍋");
                Thread.sleep(20);
                System.out.print("\rSpinning... ⭐🍋🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆🌟🍉");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🌟🌟🌟");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆⭐🍉");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍒🍒🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... ⭐🌟🍉");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🌟🍋🍉");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆🍋🍉");
                Thread.sleep(20);
                System.out.print("\rSpinning... ⭐🔔🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆🍉🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🔔🍋🍉");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆⭐🍋");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍋🍉🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🌟🍋🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... ⭐🌟🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆🌟🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆🔔🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... ⭐🔔🍋");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆🌟🔔");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🌟🔔🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆🍋🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... ⭐🍋🍉");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🔔🍉🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🌟🔔🍋");
                Thread.sleep(20);
                System.out.print("\rSpinning... ⭐🔔🍉");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆⭐🔔");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🌟🍉🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆🔔🍉");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆⭐🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🔔🍋🍒");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆🌟🍋");
                Thread.sleep(20);
                System.out.print("\rSpinning... ⭐🌟🔔");
                Thread.sleep(20);
                System.out.print("\rSpinning... 🍆🍋🍒\r");
                Thread.sleep(20);*/
            }

            row= spinRow();
            printRow(row);
            if (row[0].equals("🍆") && row[1].equals("🍆") && row[2].equals("🍆")) {
                System.out.println("BIG WIN 🥵👉🏻👌🏻💦💦");
            }
            payout=getPayout(row, bet);
            if(payout>0){
                System.out.printf("         You won £%.2f\n", payout);
                System.out.println("============================================");
            }
            else if(payout==0&&balance>=1) {
                System.out.println("         You Lost KEEP GAMBLING 🤑🫰🏻🎰");
                System.out.println("============================================");
            }
            else{
                System.out.println("   You Lost but the house always wins 😼🎰");
            }

            balance+=payout;
        }
        System.out.println("               GOOD BYE 👋🏻👋🏻");
        System.out.println("============================================");
        scanner.close();
    }
    static String[] spinRow(){
        String[] emoji={"🍆","⭐","🌟","🔔","🍋","🍉","🍒"};
        String[] row = new String[3];
        Random random = new Random();
        for (int i=0;i<3;i++){
            row[i]=emoji[random.nextInt(emoji.length)];
        }
        return row;
    }
    static void printRow(String[] row){
        System.out.println("\r============================================");
        System.out.println("               "+String.join(" | ", row));
        System.out.println("============================================");
    }
    static double getPayout(String[] row, double bet) {
        String a = row[0];
        String b = row[1];
        String c = row[2];

        if (a.equals("🍆") && b.equals("🍆") && c.equals("🍆")) {
            return bet * 50;
        }
        if (a.equals("🌟") && b.equals("🌟") && c.equals("🌟")) {
            return bet * 25;
        }
        if (a.equals("⭐") && b.equals("⭐") && c.equals("⭐")) {
            return bet * 18;
        }
        if (a.equals("🔔") && b.equals("🔔") && c.equals("🔔")) {
            return bet * 12;
        }
        if (a.equals("🍉") && b.equals("🍉") && c.equals("🍉")) {
            return bet * 9;
        }
        if (a.equals("🍋") && b.equals("🍋") && c.equals("🍋")) {
            return bet * 8;
        }
        if (a.equals("🍒") && b.equals("🍒") && c.equals("🍒")) {
            return bet * 6;
        }
        if ((a.equals("🍆") && b.equals("🍆")) ||
                (a.equals("🍆") && c.equals("🍆")) ||
                (b.equals("🍆") && c.equals("🍆"))) {
            return bet * 4;
        }
        if ((a.equals("🌟") && b.equals("🌟")) ||
                (a.equals("🌟") && c.equals("🌟")) ||
                (b.equals("🌟") && c.equals("🌟"))) {
            return bet * 3.5;
        }
        if ((a.equals("⭐") && b.equals("⭐")) ||
                (a.equals("⭐") && c.equals("⭐")) ||
                (b.equals("⭐") && c.equals("⭐"))) {
            return bet * 2.5;
        }
        if (a.equals("🍆") || b.equals("🍆") || c.equals("🍆")) {
            return bet * 1.3;
        }
        else {
            return 0;
        }
    }
}
