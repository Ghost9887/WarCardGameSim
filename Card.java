public class Card {

  private final Suites suite;
  private final Ranks rank;

  public Card(Suites suite, Ranks rank) {
    this.suite = suite;
    this.rank = rank;
  }

  @Override
  public String toString() {
    return "Suite: " + suite + " : " + "Rank: " + rank;
  }

  public Ranks getRank() {
    return rank;
  }

  public Suites getSuite() {
    return suite;
  }
}
