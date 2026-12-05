import animais.Cachorro;
import animais.Dragao;
import animais.Gato;
import animais.Pombo;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Cachorro cachorro = new Cachorro("Lili");
    cachorro.comer();
    cachorro.beber();
    cachorro.latir();
    cachorro.lamber();
    System.out.println("");

    Gato gato = new Gato("Mimi");
    gato.comer();
    gato.beber();
    gato.miar();
    System.out.println("");

    Dragao dragao = new Dragao("Falkor");
    dragao.soltarFogo();
    dragao.voar();
    dragao.comer();
    dragao.beber();
    System.out.println("");

    Pombo pombo = new Pombo("Pombo correio");
    pombo.enviarCarta();
    pombo.fazerPruh();
    pombo.getCartasEnviadas();
    pombo.voar();
    pombo.comer();
    pombo.beber();
}
