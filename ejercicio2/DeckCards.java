package ejercicio2;

import java.util.ArrayList;

/**
 * Clase principal que genera una baraja, la mezcla y muestra 5 cartas.
 */
public class DeckCards {

    public static void main(String[] args) {

        // Palos disponibles
        String[] suits = { "Spades", "Diamonds", "Club", "Heart" };
        // Valores de las cartas
        String[] values = { "Ace", "2", "3", "4", "5", "6", "7", "8",
                            "9", "10", "Jack", "Queen", "King" };

        // Lista donde se guardará la baraja
        ArrayList<Card> deck = new ArrayList<>();

        // Generación de las cartas combinando cada palo con cada valor
        for (String suit : suits) {
            for (String value : values) {
                Card card = new Card(suit, value);
                deck.add(card);  // Añadimos la carta al mazo
            }
        }

        // Mezclar la baraja intercambiando posiciones aleatorias
        for (int i = 0; i < deck.size(); i++) {
            int j = (int) Math.floor(Math.random() * deck.size());

            // Intercambio de cartas
            Card temp = deck.get(i);
            deck.set(i, deck.get(j));
            deck.set(j, temp);
        }

        // Mostrar las primeras 5 cartas ya mezcladas
        System.out.println("Cinco cartas aleatorias:");
        for (int i = 0; i < 5; i++) {
            System.out.println(deck.get(i));
        }
    }
}