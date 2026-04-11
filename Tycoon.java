import java.util.ArrayList;
import java.util.Scanner;
public class Tycoon{
    private double cash;
    private int remTurns;
    private final int startingTurns;
    private int newCommCost;

    public Tycoon (double cash, int startingTurns){
        this.cash = cash;
        this.startingTurns = startingTurns;
        if (startingTurns == 0){
            remTurns = -1;
        }
        else{
            remTurns = startingTurns;
        }
    
    }
    public double getCash(){
        return cash;
    }
    public int getRemTurns(){
        return remTurns;
    }
    public void play(){
        ArrayList<Commodity> commodities = new ArrayList<>();
        ArrayList<Double> priceChanges = new ArrayList<>();
        int numObjects = 5;
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("\n" + remTurns + " turns remaining.");
            if (commodities.size() < numObjects){
                for (int i = commodities.size(); i < numObjects; i++){
                    try {
                       commodities.add(new Commodity()); 
                    } catch (Exception e) {
                        System.out.println("Man, these commodities tweaking.");
                        i--;
                    }
                }
            }
            for (int i = 0; i < commodities.size(); i++){
                int dupes = 0;
                for (int j = i; j < commodities.size(); j++){
                    if ((commodities.get(i).getName().equals(commodities.get(j).getName()))&& i != j){
                        dupes++;
                        commodities.get(j).title = dupes + 1;
                    }
                }
                priceChanges.add(0.0);
            }
            int temp =(int) (150 * Math.pow(1.4, commodities.size() - 5));
            newCommCost = (temp / 10) * 10;
            int bad = 0;
            for (int i = 0; i < commodities.size(); i++){
                if(commodities.get(i).getPrice() > cash && remTurns == startingTurns){
                    bad++;
                }
                if (bad == commodities.size()){
                    System.out.println("Bum Start: force resetting.");
                    System.exit(0);
                }
            }
            for (int i = 0; i < commodities.size(); i++){
                System.out.println((i + 1) + ". " + commodities.get(i).toString() + " Changed " + ((Math.round(priceChanges.get(i) * 1000)) / 10.0) + "% without forcefeed.");
            }
            System.out.println("You have $ " + cash);
            System.out.println("What would you like to use? (0 to pass, " + (commodities.size() + 1) + " to add a new commodity for $" + newCommCost + ")");
            int choice = input.nextInt();
            if (0 < choice && choice <= commodities.size()){
                System.out.println("Buy (a), sell (b), or forcefeed (c)?");
                String action = input.next();
                if (action.equals("a")){
                    System.out.println("How many?");
                    int amt1 = input.nextInt();
                    cash -= commodities.get(choice - 1).buy(amt1);
                }
                else if (action.equals("b")){
                    System.out.println("How many?");
                    int amt2 = input.nextInt();
                    cash -= commodities.get(choice - 1).sell(amt2);
                }
                else{
                    boolean forceFeedCancel = false;
                    while (!forceFeedCancel){
                       System.out.println("The commodity is currently at $ " + commodities.get(choice - 1).getPrice());
                        System.out.println("How much do you want the price to increase?");
                        double increase = input.nextDouble();
                        if (increase == 0){
                            System.out.println("Forcefeed cancelled.");
                            break;
                        }
                        double s = commodities.get(choice - 1).forceFeedAmt(increase);
                        System.out.println("Are you sure you want to spend $ " + s + " to increase the price by " + increase + " ? (true/false)");
                        boolean confirm = input.nextBoolean();
                        if (s > cash){
                            System.out.println("You don't have enough cash to forcefeed that much! Forcefeed cancelled.");
                            break;
                        }
                        if (confirm){
                            cash -= commodities.get(choice - 1).forceFeed(increase);
                        }
                        else{
                            System.out.println("Do you want to cancel the forcefeed (true) or try another number(false)?");
                            forceFeedCancel = input.nextBoolean();
                        }
                        if (forceFeedCancel){
                            System.out.println("Forcefeed cancelled.");
                        } 
                    }
                    
                }
            }
            else if (choice == commodities.size() + 1){
                if (cash >= newCommCost){
                    cash-= newCommCost;
                    try {
                        commodities.add(new Commodity());
                        numObjects++;
                    } 
                    catch (Exception e) {
                        System.out.println("New commodity tweaking bruh");
                        cash += newCommCost;
                    }
                }
            }
            else{
                System.out.println("Blud really entered an invalid input, get a turn skipped L");
            }
            if (cash < 0){
                System.out.println("Do you want a loan? (enter how much, 0 to decline)");
                double loan = input.nextDouble();
                if (loan > 0){
                    cash += loan;
                    remTurns -= (int)(loan / 10);
                }
                else{
                    System.out.println("You went into debt! Honestly skill issue.");
                    System.exit(0);
                }
            }
            for (int i = 0; i < commodities.size(); i++){
                priceChanges.set(i, commodities.get(i).changePrice());
                if (commodities.get(i).isLocked()){
                    commodities.get(i).lockTimeAdd();
                }
            }

            if(remTurns > 0){
                remTurns--;
            }
            if(remTurns == 0){
                System.out.println("Game over! You ended with $" + cash);
                System.exit(0);
                input.close();
            }
            if (remTurns == -1 && cash > 0){
                remTurns = -1;
            }
        }
    }
}
