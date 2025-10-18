import java.util.Random;

public class Slots {
    Random random = new Random();

    private double balance = 100;
    private double bet;
    private double payout;
    public double getBalance(){
        return this.balance;
    }
    public double getBet(){
        return this.bet;
    }
    public void setBalance(double bal){
        this.balance=bal;
    }

    public void setBet(double bt){
        this.bet=bt;
    }
    public void setPayout(double pay){
        this.payout=pay;
    }

    public double getterPayout(){
        return this.payout;
    }



    private final String[] emoji={"🍆","⭐","🌟","🔔","🍋","🍉","🍒"};
    public String[] spinRow(){

        String[] row = new String[3];
        for (int i=0;i<3;i++){
            row[i]=emoji[random.nextInt(emoji.length)];
        }
        return row;
    }
    public void printRow(String[] row){
        System.out.println("\r============================================");
        System.out.println("               "+String.join(" | ", row));
        System.out.println("============================================");
    }
    public double getPayout(String[] row, double bet) {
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
    public void animateRow() throws InterruptedException {
        for (int i = 0; i < random.nextInt(10,70); i++) {
            int v1=random.nextInt(emoji.length);
            int v2=random.nextInt(emoji.length);
            int v3=random.nextInt(emoji.length);
            System.out.printf("\rSpinning... %s %s %s\r",emoji[v1],emoji[v2],emoji[v3]);
            //noinspection BusyWait
            Thread.sleep(150);
        }
    }
}
