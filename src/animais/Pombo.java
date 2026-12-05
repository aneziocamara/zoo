package animais;

public class Pombo extends Ave {
    private String nome;
    private int cartasEnviadas;

    public Pombo(String nome) {
        super(nome);
    }

    public void fazerPruh() {
        System.out.printf("%s arrulhou.\n", getNome());
    }

    public int enviarCarta() {
        for (cartasEnviadas = 10; cartasEnviadas < 20; cartasEnviadas++) {
            System.out.printf("%s enviou " + cartasEnviadas + " cartas.\n", getNome());
        }
        return 0;
    }

    public int getCartasEnviadas() {
        return cartasEnviadas;
    }
}
