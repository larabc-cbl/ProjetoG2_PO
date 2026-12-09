package back_end;

public class Administrador extends Utilizador {

    // Método construtor
    public Administrador(int id, String nome, String email, String password) throws SistemaException {
        super(id, nome, email, password);
    }

    // Outros métodos
    @Override
    public String toString() {
        return "[Administrador] " + super.toString();
    }

}
