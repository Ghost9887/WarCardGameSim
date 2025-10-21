import java.util.ArrayList;
import java.util.Random;

public class Player {

  private final ArrayList<Card> playerDeck;

  public Player(ArrayList<Card> deck) {
    playerDeck = deck;
  }

  public void printPlayerDeck() {
    for (Card card : playerDeck) {
      System.out.println(card.toString());
    }
  }

  public void printDeckSize() {
    System.out.println("Player Deck Size: " + playerDeck.size());
  }

  public int getDeckSize() {
    return playerDeck.size() - 1;
  }

  public void printTopCard() {
    System.out.println("Suite: " + playerDeck.get(getDeckSize()).getSuite() + " : " + "Rank: "
        + playerDeck.get(getDeckSize()).getRank() + " | Deck Size: " + getDeckSize());
  }

  public Card getTopCard() {
    Card card = playerDeck.get(getDeckSize());
    removeTopCard();
    return card;
  }

  private void removeTopCard() {
    playerDeck.remove(getDeckSize());
  }

  public void addCards(Card card1, Card card2) {
    playerDeck.addFirst(card1);
    playerDeck.addFirst(card2);
  }

  public void addAllCards(ArrayList<Card> table) {
    for (int i = 0; i < table.size(); i++) {
      playerDeck.addFirst(table.get(i));
    }
  }
}
