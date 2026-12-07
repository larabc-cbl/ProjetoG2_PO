package back_end;

public class Explorador extends Habitante {

    // Método construtor
    public Explorador(int id, String nome, String email, String password) {
        super(id, nome, email, password);
    }

    @Override
    public String getProfissao() {
        return "Explorador";
    }
}
