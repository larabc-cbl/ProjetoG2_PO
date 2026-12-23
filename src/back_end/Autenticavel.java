package back_end;

/*
Uma interface só diz o que tem de existir (métodos sem código); cada classe decide como o faz.
define o "contrato" de quem se pode autenticar no sistema
quem a implementa, neste caso o utilizador, é obrigado a ter os métodos aqui declarados
permite ao Sistema.autenticar() trabalhar com qualquer tipo de utilizador
*/

public interface Autenticavel {

    boolean autenticar(String password);
    //Obriga quem implementa Autenticavel a ter um método que recebe uma password e 
    //devolve true se for válida ou false se não for

    String getEmail();
    //Obriga quem implementa Autenticavel a expor o email (que já existe em Utilizador via getEmail())
}
