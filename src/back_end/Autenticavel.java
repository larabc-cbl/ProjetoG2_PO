package back_end;

public interface Autenticavel {

    boolean autenticar(String password);
    //Obriga quem implementa Autenticavel a ter um método que recebe uma password e 
    //devolve true se for válida ou false se não for

    String getEmail();
    //Obriga quem implementa Autenticavel a expor o email (que já existe em Utilizador via getEmail())
}
