package back_end;

import java.util.ArrayList;
import java.util.List;

public abstract class Habitante extends Utilizador {

    private String profissao;
    private int missoesRealizadas;
    private int descobertasRegistadas;
    private List<Missao> arrayMissoes;
    private List<Descoberta> arrayDescobertas;

    // Método construtor
    public Habitante(int id, String nome, String email, String password) throws SistemaException {
        super(id, nome, email, password);
        this.missoesRealizadas = 0;
        this.descobertasRegistadas = 0;
        this.arrayMissoes = new ArrayList<>();
        this.arrayDescobertas = new ArrayList<>();
    }

    // Métodos get e set
    public int getMissoesRealizadas() {
        return missoesRealizadas;
    }

    public int getDescobertasRegistadas() {
        return descobertasRegistadas;
    }

    public List<Missao> getMissoes() {
        return arrayMissoes;
    }

    public List<Descoberta> getDescobertas() {
        return arrayDescobertas;
    }

    public void setMissoesRealizadas(int missoesRealizadas) {
        this.missoesRealizadas = missoesRealizadas;
    }

    public void setDescobertasRegistadas(int descobertasRegistadas) {
        this.descobertasRegistadas = descobertasRegistadas;
    }

    // Outros métodos
    public void registarMissaoRealizada(Missao missao) {
        if(missao != null && !arrayMissoes.contains(missao))
            arrayMissoes.add(missao);
    }
    
    public void registarDescoberta(Descoberta descoberta) {
        if(descoberta != null && !arrayDescobertas.contains(descoberta))
            arrayDescobertas.add(descoberta);
    }
    
    
    public abstract String getProfissao();

    @Override
    public String toString() {
        return super.toString() + String.format("Profissão: %s | Missões: %d | Descobertas: %d",
                getProfissao(), missoesRealizadas, descobertasRegistadas);
    }

}
