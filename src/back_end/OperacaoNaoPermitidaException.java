
package back_end;

/** Regras violadas: remover colónia com habitantes, concluir missão que não está em curso, ... */
public class OperacaoNaoPermitidaException extends SistemaException{

    public OperacaoNaoPermitidaException(String mensagem) {
        super(mensagem);
    }
    
}
