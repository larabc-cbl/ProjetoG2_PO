package back_end;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/*
nasce sempre planeada e o Sistema é quem faz as mudanças de estado
*/

public class Missao implements Serializable {
   
    private final int idMissao;
    private String designacao;
    private String objetivo;
    private Gestor gestorResponsavel;
    private Estado estadoMissao; 
    private final List<Habitante> equipaParticipante;

    // Método construtor
    public Missao(int idMissao, String designacao, String objetivo, Gestor gestorResponsavel) throws SistemaException {
        if(gestorResponsavel == null)
            throw new SistemaException("A missão precisa de ter um gestor responsável.");
        
        this.idMissao = idMissao;
        setDesignacao(designacao);
        setObjetivo(objetivo);
        this.gestorResponsavel = gestorResponsavel;
        this.estadoMissao = Estado.PLANEADA;
        this.equipaParticipante = new ArrayList<>();
    }

    // Métodos get e set
    public int getIdMissao() {
        return idMissao;
    }

    public String getDesignacao() {
        return designacao;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public Gestor getGestorResponsavel() {
        return gestorResponsavel;
    }

    public Estado getEstadoMissao() {
        return estadoMissao;
    }

    //devolve uma cópia da equipa (encapsulamento)
    public List<Habitante> getEquipaParticipantes() {
        return new ArrayList<>(equipaParticipante);
    }

    // Valida que a designação não é nula nem vazia. É final porque o construtor a chama.
    public final void setDesignacao(String designacao) throws SistemaException {
        if(designacao == null || designacao.isBlank()){
            throw new SistemaException("A designacao da missão é obrigatória.");
        }
        this.designacao = designacao;
    }

    // Valida que o objetivo não é nulo nem vazio. É final porque o construtor a chama.
    public final void setObjetivo(String objetivo)  throws SistemaException {
        if(objetivo == null || objetivo.isBlank()){
            throw new SistemaException("O objetivo da missão é obrigatório.");
        }
        this.objetivo = objetivo;
    }

    public void setGestorResponsavel(Gestor gestorResponsavel) {
        this.gestorResponsavel = gestorResponsavel;
    }

    //só void pq o estado só muda em Sistema
    //o estado só muda através do Sistema (iniciarMissao e concluirMissao), que valida as regras
    void setEstadoMissao(Estado estadoMissao) {
        this.estadoMissao = estadoMissao;
    }

    //Junta um habitante à equipa (sem null nem repetidos)
    void adicionarParticipante(Habitante h){
        if(h != null && !equipaParticipante.contains(h))
            equipaParticipante.add(h);
    }
    
    //Tira um habitante da equipa
    void removerParticipante(Habitante h){
        equipaParticipante.remove(h);
    }

    // Outros métodos
    public String getInformacao() {
        return String.format("Missão %d: %s | Estado: %s | Gestor: %s | Equipa: %d | Objetivo: %s",
                idMissao, designacao, estadoMissao, gestorResponsavel.getNome(), equipaParticipante.size(), objetivo);
    }
    
    //Se dois objetos são iguais segundo o equals, têm de ter o mesmo hasCode. se isso falhar, um HashMap pode não encontrar o objeto mesmo que ele exista 
    //usa o idMissao (imutável)
    @Override
    public boolean equals(Object o) {
        if (this == o) 
            return true;
        if (!(o instanceof Missao outra)) 
            return false;
        return idMissao == outra.idMissao;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMissao);
    }
    
    @Override
    public String toString(){
        return getInformacao();
    }
}
