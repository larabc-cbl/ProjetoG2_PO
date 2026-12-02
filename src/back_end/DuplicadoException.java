
package back_end;

/** Email repetido, nome de colónia repetido, participante repetido, ... */
public class DuplicadoException extends SistemaException {

    public DuplicadoException(String mensagem) {
        super(mensagem);
    }    
}
