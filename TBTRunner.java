import java.util.Scanner;
public class TBTRunner {
    public static void main(String[] args){
        System.out.println("An Exponential Games Production");
        wait(1000);
        System.out.println("\n\n\n\n");
        System.out.println("Welcome to Text-Based Tycoon! (v 1.1a)");
        System.out.println("Your goal is to get as much money as possible.");
        System.out.println("Select a difficulty level from 1-5, 5 is the hardest.");
        Scanner input = new Scanner(System.in);
        int difficulty = input.nextInt();
        double startCash = switch(difficulty){
            case 1 -> 250;
            case 2 -> 175;
            case 3 -> 100;
            case 4 -> 50;
            case 5 -> 20;
            case 6 ->{
                System.out.println("So you have chosen... getting actually fried. gl I guess");
                yield (int)(Math.random() * 4) + 2;
            }
            default -> {
                System.out.println("Invalid difficulty, defaulting to medium");
                yield 100;
            }
        };
        System.out.println("How many actions do you want the game to last? 0 if infinite");
        int turns = input.nextInt();
        Tycoon game = new Tycoon(startCash, turns);
        game.play();
        input.close();



        
    }
    public static void wait(int ms){
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            System.out.println("Wait error.");
        }
    }
}