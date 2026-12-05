package animais;

public class Dragao extends Ave{
    private String nome;

    public Dragao(String nome) {
        super(nome);
    }

    public void soltarFogo(){
        System.out.printf("%s soltou fogo.\n", getNome());
    }

}
