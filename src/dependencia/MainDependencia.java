package dependencia;

public class MainDependencia {
    public static void main(String[] args) {
        Jugador j1 = new Jugador("Salem");

        Carta c1 = new Carta("Montapuercos", 14, 4, "Especial");
        Carta c2 = new Carta("Megacaballero", 14, 7, "Legendaria");

        j1.usarCarta(c1);
        j1.usarCarta(c2);

    }
}
