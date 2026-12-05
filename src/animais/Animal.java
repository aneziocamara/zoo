package animais;

public class Animal {
private String nome;

    public Animal(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void comer(){
//        String mensagem = String.format("%s comeu", getNome());
//        System.out.println(mensagem);

        System.out.printf("%s comeu.\n", getNome());
    }

    public void beber(){
        System.out.printf("%s bebeu.\n", getNome());
    }
}
