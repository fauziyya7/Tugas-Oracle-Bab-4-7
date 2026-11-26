import java.util.Random;
import java.util.Scanner;

class Card {
    String suit;
    String name;
    int points;

    Card(int n1, int n2) {
        suit = getSuit(n1);
        name = getName(n2);
        points = getPoints(name);
    }

    public String getSuit(int n) {
        switch (n) {
            case 1: return "Spades";
            case 2: return "Hearts";
            case 3: return "Diamonds";
            case 4: return "Clubs";
            default: return "Unknown";
        }
    }

    public String getName(int n) {
        switch (n) {
            case 1: return "Ace";
            case 2: return "Two";
            case 3: return "Three";
            case 4: return "Four";
            case 5: return "Five";
            case 6: return "Six";
            case 7: return "Seven";
            case 8: return "Eight";
            case 9: return "Nine";
            case 10: return "Ten";
            case 11: return "Jack";
            case 12: return "Queen";
            case 13: return "King";
            default: return "Unknown";
        }
    }

    public int getPoints(String cardName) {
        if (cardName.equals("Ace")) {
            return 11;
        } else if (cardName.equals("Jack") || cardName.equals("Queen") || cardName.equals("King")) {
            return 10;
        } else if (cardName.equals("Two")) {
            return 2;
        } else if (cardName.equals("Three")) {
            return 3;
        } else if (cardName.equals("Four")) {
            return 4;
        } else if (cardName.equals("Five")) {
            return 5;
        } else if (cardName.equals("Six")) {
            return 6;
        } else if (cardName.equals("Seven")) {
            return 7;
        } else if (cardName.equals("Eight")) {
            return 8;
        } else if (cardName.equals("Nine")) {
            return 9;
        } else if (cardName.equals("Ten")) {
            return 10;
        }
        return 0;
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }
}

class Deck {
    Card[] cardArray = new Card[52];
    int nextCardIndex = 0;

    Deck() {
        int suits = 4;
        int cardType = 13;
        int cardCount = 0;
        for (int i = 1; i <= suits; i++) {
            for (int j = 1; j <= cardType; j++) {
                cardArray[cardCount] = new Card(i, j);
                cardCount++;
            }
        }
    }

    public void shuffle() {
        Random rand = new Random();
        for (int i = cardArray.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            Card temp = cardArray[i];
            cardArray[i] = cardArray[j];
            cardArray[j] = temp;
        }
        nextCardIndex = 0;
    }

    public Card dealCard() {
        if (nextCardIndex < cardArray.length) {
            return cardArray[nextCardIndex++];
        }
        return null;
    }

    public void print() {
        for (int i = 0; i < cardArray.length; i++) {
            System.out.println(cardArray[i]);
        }
    }
}

class Hand {
    Card[] cards = new Card[5];
    int cardCount = 0;

    public void addCard(Card c) {
        if (c != null && cardCount < cards.length) {
            cards[cardCount] = c;
            cardCount++;
        }
    }

    public int getTotalPoints() {
        int total = 0;
        int aceCount = 0;

        for (int i = 0; i < cardCount; i++) {
            total += cards[i].points;
            if (cards[i].name.equals("Ace")) {
                aceCount++;
            }
        }

        while (total > 21 && aceCount > 0) {
            total -= 10;
            aceCount--;
        }

        return total;
    }

    public void printHand(String owner) {
        System.out.println("--- Kartu " + owner + " ---");
        for (int i = 0; i < cardCount; i++) {
            System.out.println("  * " + cards[i]);
        }
        System.out.println("Total poin " + owner + ": " + getTotalPoints());
    }
}

public class Soal7_DeckGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Deck deck = new Deck();

        deck.shuffle();
        System.out.println("Deck sudah diacak! 5 kartu teratas setelah diacak:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  " + deck.cardArray[i]);
        }
        System.out.println();

        Hand playerHand = new Hand();
        playerHand.addCard(deck.dealCard());
        playerHand.addCard(deck.dealCard());
        playerHand.printHand("Pemain");

        while (playerHand.cardCount < 5 && playerHand.getTotalPoints() <= 21) {
            System.out.print("Apakah Anda ingin mengambil kartu lagi? (y/n): ");
            String jawab = input.next();
            if (jawab.equalsIgnoreCase("y")) {
                playerHand.addCard(deck.dealCard());
                playerHand.printHand("Pemain");
            } else {
                break;
            }
        }

        int playerPoints = playerHand.getTotalPoints();
        if (playerPoints > 21) {
            System.out.println("\nPoin Anda melebihi 21! Anda kalah.");
            input.close();
            return;
        }

        System.out.println();
        Hand dealerHand = new Hand();
        dealerHand.addCard(deck.dealCard());
        dealerHand.addCard(deck.dealCard());

        while (dealerHand.getTotalPoints() < 16 && dealerHand.cardCount < 5) {
            dealerHand.addCard(deck.dealCard());
        }
        dealerHand.printHand("Dealer");

        int dealerPoints = dealerHand.getTotalPoints();
        System.out.println("\n=== HASIL AKHIR ===");
        if (dealerPoints > 21) {
            System.out.println("Dealer melebihi 21! Anda MENANG!");
        } else if (playerPoints > dealerPoints) {
            System.out.println("Poin Anda (" + playerPoints + ") lebih tinggi dari Dealer (" + dealerPoints + "). Anda MENANG!");
        } else if (dealerPoints > playerPoints) {
            System.out.println("Dealer (" + dealerPoints + ") mengalahkan Anda (" + playerPoints + "). Anda KALAH!");
        } else {
            System.out.println("Seri! Poin sama-sama " + playerPoints + ".");
        }

        input.close();
    }
}