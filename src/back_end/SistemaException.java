package back_end;

/*Excecao base de todo o back_end
serve para o front_end apanhar qualquer erro de regra com um único catch
é uma checked exceptioin, por isso o compilador obriga a tratá-la
*/

public class SistemaException extends Exception {

    public SistemaException() {
    }

    public SistemaException(String mensagem) {
        super(mensagem);
    }

}
