package back_end;

/*
 é lançada quando se tenta criar alguma coisa que já existe, como o email, colonia, missao
 */
public class DuplicadoException extends SistemaException {

    public DuplicadoException(String mensagem) {
        super(mensagem);
    }
}
