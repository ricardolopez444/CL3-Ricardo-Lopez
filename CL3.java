import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
// DO NOT ADD ANY ADDITIONAL IMPORTS ------

public class CL3{

  // TODO: IMPLEMENT main() METHOD LOGIC TO CREATE A GAME AND INTERACT WITH THE USER
  public static void main(String[] args) {
    
    // initialize variables for running the game
    boolean gameRunning = true;
    boolean firstRun = true;
    String universe = "";
    int userDecision = 0;

    // create Game object
    Game ultimate = new Game();

    // // Create menu loop so that, after every option (except exit), user comes back to menu
    while (gameRunning) {
      
      // create set up loop so user decides what universe to play in
      while (firstRun){
        ultimate.setupGame(); // calls setup method only at the beginning and when user selects option 5
        firstRun = false; // set condition equal to false to not change the universe after every option
      }
      
      // call main menu method to store the player's decision as an int 
      userDecision = mainMenu(ultimate);

      // start comparing the user's decision and executing each option

      if (userDecision == 1){  // user selects one player game
        ultimate.playOptionOne();

      } else if (userDecision == 2){ // user selects two player game
        ultimate.playOptionTwo();

      } else if (userDecision == 3){ // user selects ultimate fiesta game
        ultimate.FiestaPrep();

      } else if (userDecision == 4){ // user selects to watch a recursive battle
        ultimate.accessingRecursiveBattle();

      } else if (userDecision == 5){ // user selects to change universe
        firstRun = true;
        continue;

      } else if (userDecision == 6){ // user selects to see the credits

        System.out.print("--- GAME CREDITS --- \nCode developed by Ricardo Lopez \nNovember 30th 2025 \nSources: CS1301 and CS1101 Unit 1, 2, and 3 Material, Assisted by Montserrat Molina\n");  //Credits information
        System.out.println();

      } else if (userDecision == 7){ // user selects to terminate the game

        System.out.print("Thank you for playing. See you later!");
        break;    // use the break to exit the loop and end the program

      } else { // user did not select a valid option so it asks again
        System.out.println("Option is not valid. Please select another option.");
      }


    }

  }

  // TODO: Implement any additional methods as needed for CL3 logic.

  // =================
  // MAIN MENU METHOD
  // =================

  public static int mainMenu(Game game){


    // =================
    // Welcome Message
    // =================

    System.out.println("Welcome to Ultimate Battle Simulator! \nWhat would you like to do? Select one of the options below.");
    System.out.println("1. Play a one player game \n2. Play a two player game \n3. Ultimate Fiesta Mode \n4. Watch a Recursive Battle \n5. Change Universe \n6. View game credits \n7. Exit");

    //Player chooses an option

    int decisionMenu = game.inputValidator();
      
    while(decisionMenu<0 || decisionMenu>7){  //Checks if the option entered is valid
      System.out.println("Sorry. That is not an option available. Please try again.");  // if not, it asks the user to select another option and restart the loop
      decisionMenu = game.inputValidator();
    }

    System.out.println();

    return decisionMenu; // returns the integer that corresponds to the option that user selected
    
  }

}