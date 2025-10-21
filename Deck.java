import java.util.*;

public class Deck {

  private final ArrayList<Card> deck = new ArrayList<>();

  public Deck() {
    for (Suites suite : Suites.values()) {
      for (Ranks rank : Ranks.values()) {
        deck.add(new Card(suite, rank));
      }
    }
  }

  public void shuffleDeck() {
    // built in method by java
    Collections.shuffle(deck);
  }

  public ArrayList<Card> splitDeck(int playerNumber) {
    if (playerNumber == 1) {
      return new ArrayList<>(deck.subList(0, deck.size() / 2));
    } else if (playerNumber == 2) {
      return new ArrayList<>(deck.subList(deck.size() / 2, deck.size()));
    } else {
      System.out.println("Too many players!");
      return new ArrayList<>();
    }
  }

  public void printAllCards() {
    for (Card card : deck) {
      System.out.println(card.toString());
    }
  }

  public void printDeckSize() {
    System.out.println("Deck size: " + deck.size());
  }
}
