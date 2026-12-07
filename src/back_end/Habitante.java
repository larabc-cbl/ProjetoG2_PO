package back_end;

import java.util.ArrayList;
import java.util.List;

public abstract class Habitante extends Utilizador {

    private String profissao;
    private int missoesRealizadas;
    private int descobertasRegistadas;
    private List<Missao> missoes;
    private List<Descoberta> descobertas;

    // Método construtor
    public Habitante(int id, String nome, String email, String password) {
        super(id, nome, email, password);
        this.missoesRealizadas = 0;
        this.descobertasRegistadas = 0;
        this.missoes = new ArrayList<>();
        this.descobertas = new ArrayList<>();
    }

    // Métodos get e set
    public int getMissoesRealizadas() {
        return missoesRealizadas;
    }

    public int getDescobertasRegistadas() {
        return descobertasRegistadas;
    }

    public List<Missao> getMissoes() {
        return missoes;
    }

    public List<Descoberta> getDescobertas() {
        return descobertas;
    }

    public void setMissoesRealizadas(int missoesRealizadas) {
        this.missoesRealizadas = missoesRealizadas;
    }

    public void setDescobertasRegistadas(int descobertasRegistadas) {
        this.descobertasRegistadas = descobertasRegistadas;
    }

    // Outros métodos
    public abstract String getProfissao();

    @Override
    public String toString() {
        return String.format("Profissão: %s | Missões: %d | Descobertas: %d",
                getProfissao(), missoesRealizadas, descobertasRegistadas);
    }

}
