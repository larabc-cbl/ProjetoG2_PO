package back_end;

import java.util.ArrayList;
import java.util.List;

/*gestor de colónias
supervisiona missões, guarda a lista das missões que superviviona
número de missões supervisionadas é calculado a partir da lista (nunca fica desatualizada)
*/

public class Gestor extends Utilizador {

    private final List<Missao> listaMissoesSupervisionadas;

    // Método construtor
    public Gestor(int id, String nome, String email, String password) throws SistemaException {
        super(id, nome, email, password);
        this.listaMissoesSupervisionadas = new ArrayList<>();
    }

    // Métodos get e set
    
    //devolve uma cópia da lista: quem a recebe pode ler mas não consegue alterar a lista original (encapsulamento)
    public List<Missao> getMissoesSupervisionadas() {
        return new ArrayList<>(listaMissoesSupervisionadas);
    }

    //devolve o número de missões supervisionadas
    //quem a recebe pode ler mas não consegue alterar a lista original (encapsulamento)
    public int getNumMissoesSupervisionadas() {
        return listaMissoesSupervisionadas.size();
    }
    
    // Outros métodos
    
    //só o sistema pode alterar a lista
    //Não adiciona se for null ou se já lá estiver
    void adicionarMissaoSupervisionada(Missao missao) {
        if (missao != null && !listaMissoesSupervisionadas.contains(missao)) {
            listaMissoesSupervisionadas.add(missao);
        }
    }

    //remove a missão da lista.
    public void removerMissaoSupervisionada(Missao missao) {
        listaMissoesSupervisionadas.remove(missao);
    }

    @Override
    public String toString() {
        return String.format("[Gestor] %s | Missoes Supervisionadas: %d",
                super.toString(), getNumMissoesSupervisionadas());
    }
}
