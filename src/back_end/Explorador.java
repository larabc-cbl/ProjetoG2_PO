package back_end;

/*
só precisa de dizer qual a profissão
*/

public class Explorador extends Habitante {

    // Método construtor
    public Explorador(int id, String nome, String email, String password) throws SistemaException {
        super(id, nome, email, password);
    }

    
    //implementa o método abstrato de Habitante
    @Override
    public String getProfissao() {
        return "Explorador";
    }
}
