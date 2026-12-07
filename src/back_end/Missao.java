
package back_end;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class Missao implements Serializable{
    private final int idMissao;
    private String designacao;
    private String objetivo;
    private Gestor gestorResponsavel;
    private String estadoMissao;
    private List<Habitante> equipaParticipantes;
    
    
    
    // Método construtor
    
    public Missao() {
        
    }
    
    
    
    // Métodos get e set
    
    public String getDesignacao() {
        return designacao;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public Gestor getGestorResponsavel() {
        return gestorResponsavel;
    }

    public String getEstadoMissao() {
        return estadoMissao;
    }

    public List<Habitante> getEquipaParticipantes() {
        return equipaParticipantes;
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
    
    
    
    // Outros métodos

    
    
    
    
    
    
    
    
}
