import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {

  public void startGame() {
    // int numberOfPlayers;
    Scanner scanner = new Scanner(System.in);
    System.out.println("Welcome to War!");
    System.out.println("\n");
    System.out.println(
        """
            Rules:
            1. Each player reveals their top card
            2. The owner of the higer rank card(number on the card) gets both cards that were played added to the bottom of the deck
            3. If both cards have a equal rank you enter WAR
            4. During WAR both players place their 2 top card and (one flipped down, one flipped up) the one with the higher rank takes all the cards from the pile to the bottom of the deck
            5. If during WAR both cards have the same rank you enter WAR again
            6. The player with less than 2 cards left loses
            """);
    System.out.println("Press any key to play...");
    scanner.next();
    scanner.close();
    Deck deck = new Deck();
    deck.shuffleDeck();
    Player player1 = new Player(deck.splitDeck(1));
    Player player2 = new Player(deck.splitDeck(2));

    playGame(player1, player2);
  }

  public void playGame(Player player1, Player player2) {
    boolean war = false;
    ArrayList<Card> table = new ArrayList<>();
    while (true) {
      if (player1.getDeckSize() < 2) {
        System.out.println("Player 1 has Won!");
        System.out.println("Thank you for playing!");
        break;
      }
      if (player2.getDeckSize() < 2) {
        System.out.println("Player 2 has Won!");
        System.out.println("Thank you for playing!");
        break;
      }

      // print the players cards
      player1.printTopCard();
      player2.printTopCard();

      // Get top cards
      Card card1 = player1.getTopCard();
      Card card2 = player2.getTopCard();

      // add to the table
      table.add(card1);
      table.add(card2);

      // LOGIC
      if (!war) {
        int condition = compareCards(card1, card2);
        if (condition == 0) {
          System.out.println("Player 1 has won this round");
          player1.addCards(card1, card2);
          table.clear();
          war = false;
        } else if (condition == 1) {
          System.out.println("Player 2 has won this round");
          player2.addCards(card1, card2);
          table.clear();
          war = false;
        } else if (condition == 2) {
          war = true;
          System.out.println("WAR!!!!");
        } else {
          System.out.println("Unexpected behaviour");
        }
      } else {
        Card array[] = {
            player1.getTopCard(),
            player1.getTopCard(),
            player2.getTopCard(),
            player2.getTopCard()
        };
        for (int i = 0; i < array.length; i++) {
          table.add(array[i]);
        }
        Random rand = new Random();
        int condition = compareCards(array[rand.nextInt(0, 1)], array[rand.nextInt(2, 3)]);
        if (condition == 0) {
          System.out.println("Player 1 has won WAR");
          player1.addAllCards(table);
          table.clear();
          war = false;
        } else if (condition == 1) {
          System.out.println("Player 2 has won WAR");
          player2.addAllCards(table);
          table.clear();
          war = false;
        } else {
          System.out.println("WAR");
        }
      }

      System.out.println("\n");

      // delay
      int secondsToSleep = 1;
      try {
        Thread.sleep(secondsToSleep * 1000);
      } catch (InterruptedException ie) {
        Thread.currentThread().interrupt();
      }
    }
  }

  public int compareCards(Card card1, Card card2) {
    if (card1.getRank().getRank() > card2.getRank().getRank()) {
      return 0;
    } else if (card1.getRank().getRank() < card2.getRank().getRank()) {
      return 1;
    } else
      return 2;
  }

  public static void main(String args[]) {
    new Main().startGame();
  }

}
