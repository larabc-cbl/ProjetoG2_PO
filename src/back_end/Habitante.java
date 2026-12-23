package back_end;

import java.util.ArrayList;
import java.util.List;

/*
classe abstrata dos três tipos de habitantes (Cientista, Engenheiro, Explorador)
as estatísticas (missões realizadas e descobertas) são calculadas a partir das listas
*/

public abstract class Habitante extends Utilizador {

    private final List<Missao> listaMissoes; //missões em que participou
    private final List<Descoberta> listaDescobertas; //descobertas que registou

    // Método construtor
    public Habitante(int id, String nome, String email, String password) throws SistemaException {
        super(id, nome, email, password);
        this.listaMissoes = new ArrayList<>();
        this.listaDescobertas = new ArrayList<>();
    }

    // Métodos get e set
    
    //missões concluídas em que participou
    //percorre as missões do habitante e conta só as que estão CONCLUIDA
    public int getMissoesRealizadas() {
        int totalMR = 0; 
        for(Missao m : listaMissoes){
            if(m.getEstadoMissao() == Estado.CONCLUIDA)
                totalMR++;
        }
        return totalMR;
    }

    //o tamanho da lista de descobertas
    public int getDescobertasRegistadas() {
        return listaDescobertas.size();
    }

    //devolve uma cópia da lista (encapsulamento)
    public List<Missao> getMissoes() {
        return new ArrayList<>(listaMissoes);
    }

    ////devolve uma cópia da lista (encapsulamento)
    public List<Descoberta> getDescobertas() {
        return new ArrayList<>(listaDescobertas);
    }


    // Outros métodos 
    // só o sistema usa estes métodos
    void registarMissaoRealizada(Missao missao) {
        if(missao != null && !listaMissoes.contains(missao))
            listaMissoes.add(missao);
    }
    
    void registarDescoberta(Descoberta descoberta) {
        if(descoberta != null && !listaDescobertas.contains(descoberta))
            listaDescobertas.add(descoberta);
    }
    
    void removerMissao(Missao missao) {
        listaMissoes.remove(missao);
    }
    
    
    //abstrato para cada subclasse implementar e dizer qual é a sua profissão
    public abstract String getProfissao();

    
    //POLIMORFISMO: aqui chamamos getProfissao() sem saber qual é o tipo; em execução o Java chama a versão
    //da subclasse certa. Por isso o mesmo código escreve "Cientista", "Engenheiro" ou "Explorador".
    @Override
    public String toString() {
        return super.toString() + String.format(" | Profissão: %s | Missões: %d | Descobertas: %d",
                getProfissao(), getMissoesRealizadas(), getDescobertasRegistadas());
    }
}
