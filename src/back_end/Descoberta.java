
package back_end;

import java.io.Serializable;
import java.time.LocalDate;

public class Descoberta implements Serializable{
    private final int idDesc;
    private Missao missaoAssociada;
    private Habitante habResponsabel;
    private String tipo;
    private String descricao;
    private LocalDate data;
    
    
    
    // Método construtor
    
    public Descoberta() {
        
    }
    
    
    
    // Métodos get e set
    
    public Missao getMissaoAssociada() {
        return missaoAssociada;
    }

    public Habitante getHabResponsabel() {
        return habResponsabel;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getData() {
        return data;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }
    
    
    
    // Outros métodos
    
    
    
    
    
    
    
    
    
    
}
