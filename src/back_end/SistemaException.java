package back_end;

/*Exceção base de todo o back_end
serve para o front_end apanhar qualquer erro de regra com um único catch,
pois as outras exceções herdam desta
é uma checked exception, por isso o compilador obriga a tratá-la
*/

public class SistemaException extends Exception {

    public SistemaException() {
    }

    public SistemaException(String mensagem) {
        super(mensagem);
    }

}
