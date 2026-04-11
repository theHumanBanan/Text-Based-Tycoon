import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class Commodity{
    private String name;
    private double price;
    private boolean lock;
    private int owned;
    private int lockTime;
    public int title;
    public Commodity(String name, double price){
        this.name = name;
        this.price = price;
        title = 1;
    }
    public Commodity() throws IOException{
        File file = new File("ComListOfNames.txt");
        Scanner input = new Scanner(file);
        int numObjects = 0;
        while(input.hasNext()){
            input.nextLine();
            numObjects++;
        }
        input.close();
        int objectNum = (int)(Math.random() * numObjects) + 1;
        input = new Scanner(file);
        numObjects = 0;
        while(input.hasNext()){
            String line = input.nextLine();
            numObjects++;
            if (numObjects == objectNum){
                String[] parts = line.split(" ");
                name = parts[0];
                price = Double.parseDouble(parts[1]);
                break;
            }
        }
        title = 1;
        input.close();
    }
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
    public double returnNumDuplicates(){
        return title - 1;
    }
    public double  changePrice(){
        double change = (int)(Math.random() * 401) - 200;
        change /= 100;
        if (change < 0){
            change /= 2;
        }
        price *= (1 + change);
        price = Math.round(price * 100) / 100.0;
        if (price < 1){
            lock = true;
            price = 1;
        }
        if(lock && change > 0){
            lock = false;
            price /= 2;
            if (price < 1){
                lock = true;
                price = 1;
            }
        }
        if (lockTime > 5){
            price = 2;
        }
        return change;
    }
    public double  buy(int amt){
        if (lock){
            System.out.println("Item locked. (Price < 1)");
            return 0;
        }
        owned += amt;
        return price * amt;
    }
    public double sell(int amt){
        if (lock){
            System.out.println("Item locked. Selling for $1.");
            return -amt;
        }
        if (amt > owned){
            amt = owned;
        }
        owned -= amt;
        return -(price * amt);

    }
    public double forceFeedAmt(double increase){
        double a = 5.0 / Math.sqrt(price);
        double b = Math.pow(1.25, increase * a);
        b *= 100 * price;
        b = Math.round(b);
        b /= 100;
        return b;
    }
    public double forceFeed(double increase){
        price += increase;

        return this.forceFeedAmt(increase);
    }
    public boolean isLocked(){
        return lock;
    }
    public void lockTimeAdd(){
        if (lock){
            lockTime++;
        }
    }
    @Override
    public String toString(){
        if (title > 1){
            return name + " number " + title + ": currently $" + price + " (has " + owned + ").";
        }
        if (title > 1 && lock){
            return name + " number " + title + ": LOCKED (sells for $1), (has " + owned + ").";
        }
        if (lock){
            return name + ": LOCKED (sells for $1), (has " + owned + ").";
        }
        return name + ": currently $" + price + " (has " + owned + ").";
    }
}