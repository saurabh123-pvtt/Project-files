import java.util.*;

enum Suit {
    HEARTS, DIAMONDS, SPADES, CLUBS
}

enum Rank {
    TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN, JACK, QUEEN, KING, ACE
}

class Card {
    private final Suit suit;
    private final Rank rank;

    public Card(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }

    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}

class Deck {
    private List<Card> cards = new ArrayList<>();

    
    private final List<Card> originalDeck = new ArrayList<>();

    public Deck() {
        initializeDeck();
    }

    
    private void initializeDeck() {
        cards.clear();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                Card card = new Card(suit, rank);
                cards.add(card);
                originalDeck.add(card);  
            }
        }
    }

    
    public void printDeck() {
        if (cards.isEmpty()) {
            System.out.println("Deck is empty.");
            return;
        }
        System.out.println("Cards in deck:");
        for (Card card : cards) {
            System.out.println(card);
        }
    }

    
    public void drawCard() {
        if (cards.isEmpty()) {
            System.out.println("Cannot draw from an empty deck.");
            return;
        }
        Random rand = new Random();
        int index = rand.nextInt(cards.size());
        Card drawn = cards.remove(index);
        System.out.println("You drew: " + drawn);
    }

   
    public void drawMultipleCards(int count) {
        if (cards.size() < count) {
            System.out.println("Not enough cards in deck to draw " + count + " cards.");
            return;
        }
        for (int i = 0; i < count; i++) {
            drawCard();
        }
    }

    
    public void shuffleDeck() {
        Collections.shuffle(cards);
        System.out.println("Deck shuffled.");
    }

    
    public void sortDeck() {
        cards.sort(Comparator.comparing(Card::getSuit).thenComparing(Card::getRank));
        System.out.println("Deck sorted.");
    }

    
    public void resetDeck() {
        cards = new ArrayList<>(originalDeck);
        System.out.println("Deck reset to original 52 cards.");
    }

    public int getDeckSize() {
        return cards.size();
    }
}

public class DeckOfCardsSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Deck deck = new Deck();

        while (true) {
            System.out.println("\n===== Deck of Cards Menu =====");
            System.out.println("1. Print Deck");
            System.out.println("2. Draw a Card");
            System.out.println("3. Draw Multiple Cards");
            System.out.println("4. Shuffle Deck");
            System.out.println("5. Sort Deck");
            System.out.println("6. Reset Deck");
            System.out.println("7. Exit");
            System.out.print("Choose an option (1-7): ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    deck.printDeck();
                    break;
                case 2:
                    deck.drawCard();
                    break;
                case 3:
                    System.out.print("How many cards to draw? ");
                    int count = scanner.nextInt();
                    deck.drawMultipleCards(count);
                    break;
                case 4:
                    deck.shuffleDeck();
                    break;
                case 5:
                    deck.sortDeck();
                    break;
                case 6:
                    deck.resetDeck();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
