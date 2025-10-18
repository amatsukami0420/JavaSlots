import java.util.Scanner;

public class TestSlots {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        Slots slots = new Slots();
        String[] row;
        String sep="============================================";
        System.out.println(sep);
        System.out.println("      WELCOME TO JAVA SLOTS!!! 🎰🎰🎰");
        System.out.println("         Symbols: 🍆⭐🌟🔔🍋🍉🍒");
        System.out.println(sep);
        while(slots.getBalance()>=1){
            System.out.printf("Current Balance: £%.2f\n", slots.getBalance());
            System.out.print("Place Your Bet Amount: ");
            slots.setBet(scanner.nextDouble());
            if (slots.getBet()>slots.getBalance()){
                System.out.println("Insufficient Funds.");
                continue;
            }
            else if (slots.getBet()<=0){
                System.out.println("Cannot Bet a negative amount");
                continue;
            }
            else {
                slots.setBalance(slots.getBalance()- slots.getBet());

            }
            slots.animateRow();
            row= slots.spinRow();
            slots.printRow(row);
            if (row[0].equals("🍆") && row[1].equals("🍆") && row[2].equals("🍆")) {
                System.out.println("BIG WIN 🥵👉🏻👌🏻💦💦");
            }
            slots.setPayout(slots.getPayout(row, slots.getBet()));
            if(slots.getterPayout()>0){
                System.out.printf("         You won £%.2f\n", slots.getterPayout());
                System.out.println(sep);
            }
            else if(slots.getterPayout()==0&& slots.getBalance()>=1) {
                System.out.println("         You Lost KEEP GAMBLING 🤑🫰🏻🎰");
                System.out.println(sep);
            }
            else{
                System.out.println("   You Lost but the house always wins 😼🎰");
            }

            slots.setBalance(slots.getBalance()+ slots.getterPayout());
        }
        System.out.println("               GOOD BYE 👋🏻👋🏻");
        System.out.println(sep);
        scanner.close();
    }
}
