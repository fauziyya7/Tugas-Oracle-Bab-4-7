import java.util.ArrayList;
import java.util.Scanner;

public class Card {
    private String suit, name;
    private int points;

    public Card(int n1, int n2) {
        this.suit = getSuitName(n1);
        this.name = getCardName(n2);
        this.points = getCardPoints(n2);
    }

    private String getSuitName(int n1) {
        switch (n1) {
            case 1: return "Spades";
            case 2: return "Hearts";
            case 3: return "Diamonds";
            case 4: return "Clubs";
            default: return "Unknown";
        }
    }

    private String getCardName(int n2) {
        switch (n2) {
            case 1: return "Ace";
            case 11: return "Jack";
            case 12: return "Queen";
            case 13: return "King";
            default: return String.valueOf(n2);
        }
    }

    private int getCardPoints(int n2) {
        if (n2 == 1) return 11;
        if (n2 >= 10) return 10;
        return n2;
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    public String getSuit() {
        return suit;
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }

    public static Card drawCard() {
        int suitNumber = (int) (Math.random() * 4.0 + 1);
        int faceNumber = (int) (Math.random() * 13.0 + 1);
        return new Card(suitNumber, faceNumber);
    }

    public static int getTotalPoints(ArrayList<Card> hand) {
        int total = 0;
        for (Card c : hand) {
            total += c.getPoints();
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Card> hand = new ArrayList<>();

        // Nomor 7: Dua kartu acak awal
        Card card1 = drawCard();
        Card card2 = drawCard();
        hand.add(card1);
        hand.add(card2);

        System.out.println("Kartu 1: " + card1 + " (" + card1.getPoints() + " poin)");
        System.out.println("Kartu 2: " + card2 + " (" + card2.getPoints() + " poin)");

        // Nomor 8a: Total nilai poin dua kartu acak
        System.out.println("Total poin: " + getTotalPoints(hand));

        // Nomor 8b & 8c: Tanya tambah kartu dan loop sampai poin > 21, berhenti, atau total kartu = 5
        while (getTotalPoints(hand) <= 21 && hand.size() < 5) {
            System.out.print("Apakah Anda ingin kartu lagi? (ya/tidak): ");
            String jawab = input.nextLine().trim().toLowerCase();

            if (!jawab.equals("ya") && !jawab.equals("y")) {
                break;
            }

            Card newCard = drawCard();
            hand.add(newCard);
            System.out.println("Kartu baru: " + newCard + " (" + newCard.getPoints() + " poin)");

            System.out.println("Kartu di Hand (" + hand.size() + " kartu):");
            for (Card c : hand) {
                System.out.println("- " + c + " (" + c.getPoints() + " poin)");
            }
            System.out.println("Total poin sekarang: " + getTotalPoints(hand));
        }

        System.out.println("Permainan selesai. Total poin akhir: " + getTotalPoints(hand));
        input.close();
    }
}