import java.util.Scanner;

public class JavaCraps {
    public static void main(String[] args) {
        
       //This creates a scanner object to get input from the user
        Scanner input = new Scanner(System.in);
        
        boolean keepPlaying = true;
        System.out.println("🎲 Welcome to Street Craps! 🎲");
        
        // Main game loop
        while (keepPlaying) {
            System.out.println("\n--- NEW ROUND ---");
            System.out.println("Press Enter to roll the Come Out roll...");
            input.nextLine();
            
           //Math.random() generates a double (decimal) and casts it to an integer 
           // with * 6 and +1 to generate a random number from 1-6 for each die
            int x = (int)(Math.random() * 6) + 1; 
            int y = (int)(Math.random() * 6) + 1; 
            
            int comeOutRoll = x + y;
            System.out.println("You rolled a " + comeOutRoll);
            
            //The statement checks if the player wins with either a 7 or 11, but loses if they get a 2,3, or 12
            //Or they can get a point if its any other number
            if (comeOutRoll == 7 || comeOutRoll == 11) {
                System.out.println("Pass! You win the come out roll!");
            } 
            else if (comeOutRoll == 2 || comeOutRoll == 3 || comeOutRoll == 12) {
                System.out.println("Craps! You lose.");
            } 
            else {
                // If it's not a win or loss, it becomes the Point
                int point = comeOutRoll;
                System.out.println("The Point is now: " + point);
                
                int currentRoll = 0;
                

                //Will continue rolling while the current roll is not Point
                //and it isn't 7.
                boolean dcondition = true; 
                while (!(currentRoll == point || currentRoll == 7)) {
                    System.out.println("Press Enter to roll for the point...");
                    input.nextLine(); 
                    
                    int die1 = (int)(Math.random() * 6) + 1;
                    int die2 = (int)(Math.random() * 6) + 1;
                    currentRoll = die1 + die2;
                    
                    System.out.println("You rolled a " + currentRoll);
                }
                
                // Check why the loop stopped to determine win or loss
                if (currentRoll == point) {
                    System.out.println("You hit the point! You win!");
                } else {
                    System.out.println("7 Out! You lose.");
                }
            }
            
            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = input.nextLine();
            
           //This uses a .equals() method to compare the user's response 
            //with "yes" and if they matchm the game will start another round
            if (response.equals("yes")) {
                keepPlaying = true;
            } else {
                keepPlaying = false;
                System.out.println("Thanks for playing!");
            }
        }
        
        input.close();
    }
}
