package animais;

public class Pombo extends Ave {
    private String nome;
    private int cartasEnviadas;

    public Pombo(String nome) {
        super(nome);
        cartasEnviadas = 10;
    }

    public void fazerPruh() {
        System.out.printf("%s arrulhou.\n", getNome());
    }

    public void enviarCarta() {
        System.out.printf("%s enviou " + cartasEnviadas + " cartas.\n", getNome());
        cartasEnviadas++;
    }

    public int getCartasEnviadas() {
        return cartasEnviadas;
    }
}
