// Student Sparsh Dadhich
// 10.04.2023
// CSE 123 Section AO
// TA: Eric Bae
//
// C0: Abstract Strategy Games
// A class to represent a game of Paper Tennis that implements the 
// AbstractStrategyGame interface.
import java.util.*;

public class PaperTennis implements AbstractStrategyGame {
    private int p1Score;
    private int p2Score;
    private int position;
    private boolean isPlayer1Turn;
    private int numb;
    private int round;
    

    // Constructs a new PaperTennis game.
    public PaperTennis() {
        p1Score = 50;
        p2Score = 50;
        position = 0;
        isPlayer1Turn = true;
        numb = 0;
        round = 1;
    }

    // Returns whether or not the game is over.
    public boolean isGameOver() {
        return p1Score == 0 || p2Score == 0 || position <= -2 || position >= 2;
    }

    
    // Returns the index of the winner of the game.
    // 1 if player 1 , 2 if player 2 , 0 if a tie occurred,
    // and -1 if the game is not over.
    public int getWinner() {
        if (p1Score == 0 && p2Score == 0){
            return 0;
        } else if (p1Score == 0 || position <= -2){
            return 1;
        } else if (p2Score == 0 || position >= 2){
            return 2;
        } else {
            return -1;
        }
    }

    // Returns the index of which player's turn it is.
    // 1 if player 1, 2 if player 2, -1 if the game is over
    public int getNextPlayer() {
        if (isGameOver()) {
            return -1;
        } else {
            return isPlayer1Turn ? 1 : 2;
        }
    }

    // Given the input, evaluates the bid of that the
    // the player specifies.
    // Throws an IllegalArgumentException if the bid is
    // invalid, whether it is out of bounds or too large.
    public void makeMove(Scanner input) {
        int currPlayer = getNextPlayer();
        System.out.print("Bid? ");
        int bid = input.nextInt();

        makeMove(bid, currPlayer);
    }


    // Private helper method for makeMove.
    // Given a bid and player index updates the game state based on the bid
    // This method processes a player's bid, deducts it from their current score, and determines 
    // the round winner. It also toggles the turn between Player 1 and Player 2.
    // Throws an IllegalArgumentException if the bid is invalid.
    private void makeMove(int bid, int player) {

        int currScore = 0;
        if (player == 1){
            currScore = p1Score;
        } else{
            currScore = p2Score;
        }

        if (bid < 0 || bid > currScore) {
            throw new IllegalArgumentException("Invalid bid: " + bid);
        }

        if (player == 1){
            p1Score -= bid;
            numb = bid;
        } else {
            p2Score -= bid;
            if (numb < bid){
                position += 1;
                System.out.println("Round " + round + " winner: Player 2");
                round++;
            } else if (numb > bid) {
                position -= 1;
                System.out.println("Round " + round + " winner: Player 1");
                round++;

            }
        }
        
        isPlayer1Turn = !isPlayer1Turn;
    }    

    // Returns a String containing instructions to play the game.
    public String instructions() {
        String result = "";
        result += "Paper Tennis Instructions:\n";
        result += "Players take turns bidding on their current score(0 to their current score).\n";
        result += "After both players bid, the game piece moves one space towards the player";
        result += " with the lower bid.\n";
        result += "The value of each player's bid is subtracted from their score.\n";
        result += "The game ends when either player's score reaches 0 or when the game piece ";
        result += "moves beyond -2 or +2.\n";
        result += "The player on whose side the game piece ends or if it is beyond -2 or +2 loses.";
        return result;
    }

    // Returns a String representation of the current state of the board.
    public String toString() {
        String game = "";
        game += "Player 1 Score: " + p1Score + "\n";
        game += "Player 2 Score: " + p2Score + "\n";
        game += "Game piece position: " + position;
        return game;
    }

}
