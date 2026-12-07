package back_end;

import java.util.ArrayList;
import java.util.List;

public class Gestor extends Utilizador {

    private List<Missao> missoesSupervisionadas;

    // Método construtor
    public Gestor(int id, String nome, String email, String password) {
        super(id, nome, email, password);
        this.missoesSupervisionadas = new ArrayList<>();
    }

    // Métodos get e set
    public List<Missao> getMissoesSupervisionadas() {
        return missoesSupervisionadas;
    }

    //devolve o numero de missoes supervisionadas
    public int getNumeroMissoesSupervisionadas() {
        return missoesSupervisionadas.size();
    }

    // Outros métodos
    public void criarMissao() {

    }

    /*public String atualizarMissao() {
        
    }*/
    @Override
    public String toString() {
        return "MissoesSupervisionadas:" + missoesSupervisionadas.size();
    }
}
