package back_end;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Missao implements Serializable {
    
    private static int contadorId = 1;
    private final int idMissao;
    private String designacao;
    private String objetivo;
    private Gestor gestorResponsavel;
    private Estado estadoMissao; 
    private final List<Habitante> equipaParticipante;

    // Método construtor
    public Missao(int idMissao, String designacao, String objetivo, Gestor gestorResponsavel) {
        this.idMissao = idMissao;
        this.designacao = designacao;
        this.objetivo = objetivo;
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

    public List<Habitante> getEquipaParticipantes() {
        return equipaParticipante;
    }

    public void setDesignacao(String designacao) {
        this.designacao = designacao;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public void setGestorResponsavel(Gestor gestorResponsavel) {
        this.gestorResponsavel = gestorResponsavel;
    }

    public void setEstadoMissao(Estado estadoMissao) {
        this.estadoMissao = estadoMissao;
    }

    // Outros métodos
    public static void atualizarContadorId(int proximoNumero) {
        if (proximoNumero > contadorId) {
            contadorId = proximoNumero;
        }
    }
    
    public String getInformacao() {
        return String.format("Missão %d: %s | Estado: %s | Gestor: %s | Equipa: %d | Objetivo: %s",
                idMissao, designacao, estadoMissao, gestorResponsavel.getNome(), equipaParticipante.size(), objetivo);
    }
    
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
}
