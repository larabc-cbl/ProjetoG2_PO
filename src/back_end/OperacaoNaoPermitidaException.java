package back_end;

/*
 lançada quando uma regra é violada
ex: remover colonia com habitantes, concluir missao que nã esta em curso
 */
public class OperacaoNaoPermitidaException extends SistemaException {

    public OperacaoNaoPermitidaException(String mensagem) {
        super(mensagem);
    }

}
