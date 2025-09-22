package Puissance4Console;

public class Joueur {
    private String name;
    private char symbol;

    public Joueur(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public char getSymbol() {
        return symbol;
    }
}
