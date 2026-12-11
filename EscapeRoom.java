import java.util.Scanner;

/**
- Create an escape room game where the player must navigate
- to the other side of the screen in the fewest steps, while
- avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
  /* TO-DO: Process game commands from user input:
      right, left, up, down: move player size of move, m, if player try to go off grid or bump into wall, score decreases
      jump over 1 space: player cannot jump over walls
      pick up prize: score increases, if there is no prize, penalty
      help: display all possible commands
      end: reach the far right wall, score increase, game ends, if game ends without reaching far right wall, penalty
      replay: shows number of player steps and resets the board, player or another player can play the same board
        
      if player land on a trap, spring a trap to increase score: the program must first check if there is a trap, if none exists, penalty
      Note that you must adjust the score with any method that returns a score
      Optional: create a custom image for player - use the file player.png on disk
    */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play)
    {

      // get user command and validate
      System.out.print("Enter command:");
      String input = UserInput.getValidInput(validCommands);

      /* process user commands*/

      //  .equals compares String contents (== would not work for Strings)
      // each command has a full word and a shortcut joined with || (compound Boolean)
      if (input.equals("right") || input.equals("r"))
      {
        // check for trap and spring it
        if (game.isTrap(m, 0))
        {
          // update score from trap method
          score += game.springTrap(m, 0);
        }
        // move right one space; movePlayer returns a penalty (or 0) to add to score
        score += game.movePlayer(m, 0);
        score++;
      }
      else if (input.equals("left") || input.equals("l"))
      {
        //check for trap and spring it
        if (game.isTrap(-m, 0))
        {
          // update score from trap method
          score += game.springTrap(-m, 0);
        }
        //move left one space
        score += game.movePlayer(-m, 0);
        score++;
      }
      else if (input.equals("up") || input.equals("u"))
      {
        //check for trap and spring it
        if (game.isTrap(0, -m))
        {
          // update score from trap method
          score += game.springTrap(0, -m);
        }
        //up is negative y because y increases going down the screen
        score += game.movePlayer(0, -m);
        score++;
      }
      else if (input.equals("down") || input.equals("d"))
      {
        //check for trap and spring it
        if (game.isTrap(0, m))
        {
          // update score from trap method
          score += game.springTrap(0, m);
        }
        //move down one space
        score += game.movePlayer(0, m);
        score++;
      }
      //jump right over 1 space
      else if (input.equals("jump") || input.equals("jr"))
      {
        // compound boolean check for jump right
        if (2 * m > 0 && true)
        {
          //check for trap where player lands
          if (game.isTrap(2 * m, 0))
          {
            // update score from trap method
            score += game.springTrap(2 * m, 0);
          }
          // move over 1 space right
          score += game.movePlayer(2 * m, 0);
          score++;
        }
      }
      //jump left over 1 space
      else if (input.equals("jl") || input.equals("jumpleft"))
      {
        // compound boolean check for jump left
        if (-2 * m < 0 && true)
        {
          //check for trap where player lands
          if (game.isTrap(-2 * m, 0))
          {
            // update score from trap method
            score += game.springTrap(-2 * m, 0);
          }
          // move over 1 space left
          score += game.movePlayer(-2 * m, 0);
          score++;
        }
      }
      //jump up over 1 space
      else if (input.equals("ju") || input.equals("jumpup"))
      {
        // compound boolean check for jump up
        if (-2 * m < 0 && true)
        {
          //check for trap where player lands
          if (game.isTrap(0, -2 * m))
          {
            // update score from trap method
            score += game.springTrap(0, -2 * m);
          }
          // move over 1 space up
          score += game.movePlayer(0, -2 * m);
          score++;
        }
      }
      //jump down over 1 space
      else if (input.equals("jd") || input.equals("jumpdown"))
      {
        // compound boolean check for jump down
        if (2 * m > 0 && true)
        {
          //check for trap where player lands
          if (game.isTrap(0, 2 * m))
          {
            // update score from trap method
            score += game.springTrap(0, 2 * m);
          }
          // move over 1 space down
          score += game.movePlayer(0, 2 * m);
          score++;
        }
      }
      else if (input.equals("pickup") || input.equals("p"))
      {
        //pick up a prize at current loation and adds positive prizeVal or negative penalty
        score += game.pickupPrize();
      }
      //replay command: show score and steps, reset game and score
      else if (input.equals("replay"))
      {
        // show current score and steps
        System.out.println("score: " + score);
        System.out.println("steps: " + game.getSteps());
        // reset board and score
        score += game.replay();
        score = 0;
        // tell player game and score reset
        System.out.println("game and score have been reset");
      }
      else if (input.equals("quit") || input.equals("q"))
      {
        /* uncomment when user quits */
        // uncommented so the while loop stops
        play = false;
      }
      // invalid command penalty
      else
      {
        // deduct points for invalid command
        System.out.println("invalid command, points deducted");
        score -= 5;
      }
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
