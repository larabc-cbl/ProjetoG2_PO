package back_end;

/*
lançada quando uma regra é violada
ex: remover colónia com habitantes, concluir missão que não está em curso
 */
public class OperacaoNaoPermitidaException extends SistemaException {

    public OperacaoNaoPermitidaException(String mensagem) {
        super(mensagem);
    }

}
