package back_end;

import java.util.ArrayList;
import java.util.List;

public class Gestor extends Utilizador {

    private List<Missao> arrayMissoesSupervisionadas;

    // Método construtor
    public Gestor(int id, String nome, String email, String password) throws SistemaException {
        super(id, nome, email, password);
        this.arrayMissoesSupervisionadas = new ArrayList<>();
    }

    // Métodos get e set
    public List<Missao> getMissoesSupervisionadas() {
        return arrayMissoesSupervisionadas;
    }

    //devolve o numero de missoes supervisionadas
    public int getNumMissoesSupervisionadas() {
        return arrayMissoesSupervisionadas.size();
    }

    // Outros métodos
    public void adicionarMissaoSupervisionada(Missao missao) {
        if (missao != null && !arrayMissoesSupervisionadas.contains(missao)) {
            arrayMissoesSupervisionadas.add(missao);
        }
    }

    public void removerMissaoSupervisionada(Missao missao) {
        arrayMissoesSupervisionadas.remove(missao);
    }

    @Override
    public String toString() {
        return String.format("[Gestor] %s | Missoes Supervisionadas: %d",
                super.toString(), getNumMissoesSupervisionadas());
    }
}
