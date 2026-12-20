package back_end;

/*
lancada quando se procura um entidade por id e ela nao existe
*/

public class NaoEncontradoException extends SistemaException {

    public NaoEncontradoException(String message) {
        super(message);
    }
    
    public NaoEncontradoException(String entidade, int id){
        super(String.format("Não existe %s com o id %d.", entidade, id));
    }

}
