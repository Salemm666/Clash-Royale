package agregacion;

public class MainAgregacion {
    public static void main(String[] args) {
        Mazo mazo1 = new Mazo("Mazo 1",4.1);
        Mazo mazo2 = new Mazo("Mazo 2",4.0);

        Carta c1 = new Carta("Megacaballero", 13, 7, "Legendaria");
        Carta c2 = new Carta("Globo Bombastico", 14, 5, "Epica");
        Carta c3 = new Carta("Leñador", 13, 4, "Legendaria");
        Carta c4 = new Carta("Mago Electrico", 12, 4, "Legendaria");
        Carta c5 = new Carta("Mini P.E.K.K.A", 14, 4, "Especial");
        Carta c6 = new Carta("Mago", 14, 5, "Especial");
        Carta c7 = new Carta("Mago", 14, 2, "Comun");
        Carta c8 = new Carta("Furia", 12, 2, "Epica");
        Carta c9 = new Carta("Montapuercos", 13, 4, "Especial");

        mazo1.agregarCarta(c1);
        mazo1.agregarCarta(c2);
        mazo1.agregarCarta(c3);
        mazo1.agregarCarta(c4);
        mazo1.agregarCarta(c5);
        mazo1.agregarCarta(c6);
        mazo1.agregarCarta(c7);
        mazo1.agregarCarta(c8);

        mazo2.agregarCarta(c1);
        mazo2.agregarCarta(c2);
        mazo2.agregarCarta(c3);
        mazo2.agregarCarta(c4);
        mazo2.agregarCarta(c5);
        mazo2.agregarCarta(c6);
        mazo2.agregarCarta(c7);
        mazo2.agregarCarta(c9);

        mazo1.mostrarMazo();
        mazo2.mostrarMazo();

        System.out.println("\nUna carta puede existir sin estar en un mazo:");
        System.out.println("\nNombre: " + c9.getNombre() +
                "\nNivel: " + c9.getNivel() +
                "\nCosto: " + c9.getCosto() +
                "\nCalidad: " + c9.getCalidad());
    }
}
