import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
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

    // store movement result
    int moveScore = 0;
    boolean moved = false;

    // set up game
    boolean play = true;
    while (play)
    {

      // get user command and validate
      System.out.print("Enter command:");
      String input = UserInput.getLine().toLowerCase();

      // check for trap after successful movement
      if (moved && game.isTrap(0, 0))
      {
        // update score from trap method
        score += game.springTrap(0, 0);
      }

      moved = false;

      /* process user commands */

      // .equals compares String contents (== would not work for Strings)
      // each command has a full word and a shortcut joined with || (compound Boolean)
      if (input.equals("right") || input.equals("r"))
      {
        // move right one space; movePlayer returns a penalty (or 0) to add to score
        moveScore = game.movePlayer(m, 0);
        score += moveScore;

        // check if move was successful
        if (moveScore == 0)
        {
          moved = true;
        }

        score++;
      }
      else if (input.equals("left") || input.equals("l"))
      {
        // move left one space
        moveScore = game.movePlayer(-m, 0);
        score += moveScore;

        // check if move was successful
        if (moveScore == 0)
        {
          moved = true;
        }

        score++;
      }
      else if (input.equals("up") || input.equals("u"))
      {
        // up is negative y because y increases going down the screen
        moveScore = game.movePlayer(0, -m);
        score += moveScore;

        // check if move was successful
        if (moveScore == 0)
        {
          moved = true;
        }

        score++;
      }
      else if (input.equals("down") || input.equals("d"))
      {
        // move down one space
        moveScore = game.movePlayer(0, m);
        score += moveScore;

        // check if move was successful
        if (moveScore == 0)
        {
          moved = true;
        }

        score++;
      }
      // jump right over 1 space
      else if (input.equals("jump") || input.equals("jr"))
      {
        // move over 1 space right
        moveScore = game.movePlayer(2 * m, 0);
        score += moveScore;

        // check if jump was successful
        if (moveScore == 0)
        {
          moved = true;
        }

        score++;
      }
      // jump left over 1 space
      else if (input.equals("jl") || input.equals("jumpleft"))
      {
        // move over 1 space left
        moveScore = game.movePlayer(-2 * m, 0);
        score += moveScore;

        // check if jump was successful
        if (moveScore == 0)
        {
          moved = true;
        }

        score++;
      }
      // jump up over 1 space
      else if (input.equals("ju") || input.equals("jumpup"))
      {
        // move over 1 space up
        moveScore = game.movePlayer(0, -2 * m);
        score += moveScore;

        // check if jump was successful
        if (moveScore == 0)
        {
          moved = true;
        }

        score++;
      }
      // jump down over 1 space
      else if (input.equals("jd") || input.equals("jumpdown"))
      {
        // move over 1 space down
        moveScore = game.movePlayer(0, 2 * m);
        score += moveScore;

        // check if jump was successful
        if (moveScore == 0)
        {
          moved = true;
        }

        score++;
      }
      else if (input.equals("pickup") || input.equals("p"))
      {
        // pick up a prize at current location and add positive prizeVal or negative penalty
        score += game.pickupPrize();
      }
      // help command: display all possible commands
      else if (input.equals("help") || input.equals("?"))
      {
        System.out.println("Available Commands:");
        System.out.println("right (r) - Move right");
        System.out.println("left (l) - Move left");
        System.out.println("up (u) - Move up");
        System.out.println("down (d) - Move down");
        System.out.println("jump (jr) - Jump right");
        System.out.println("jumpleft (jl) - Jump left");
        System.out.println("jumpup (ju) - Jump up");
        System.out.println("jumpdown (jd) - Jump down");
        System.out.println("pickup (p) - Pick up a prize");
        System.out.println("quit (q) - End the game");
        System.out.println("replay - Reset the game");
        System.out.println("help (?) - Show all commands");
      }
      // replay command: show score and steps, reset game and score
      else if (input.equals("replay"))
      {
        // save steps before resetting board
        int steps = game.getSteps();

        // reset board and update score
        score += game.replay();

        // show current score and steps
        System.out.println("score: " + score);
        System.out.println("steps: " + steps);

        // reset score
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
