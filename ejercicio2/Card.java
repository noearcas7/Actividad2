package ejercicio2;
/**
 * Clase que representa una carta de la baraja.
 */
public class Card {

    private String suit;   // Palo de la carta 
    private String value;  // Valor de la carta 

    /**
     * Constructor de la clase Card.
     * @param suit  Palo de la carta
     * @param value Valor de la carta
     */
    public Card(String suit, String value) {
        this.suit = suit;
        this.value = value;
    }

    /**
     * Método que devuelve la carta como texto.
     */
    @Override
    public String toString() {
        return suit + "-" + value;
    }
}