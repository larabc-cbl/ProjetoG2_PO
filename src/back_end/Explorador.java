
package back_end;


public class Explorador extends Habitante{
    
    // Método construtor
    public Engenheiro(String nome, String email) {
        super(nome, email);
    }
    
    @Override
    public String getProfissao() {
        return "Explorador";
    }
}

