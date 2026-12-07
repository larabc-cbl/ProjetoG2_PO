package back_end;

import java.io.Serializable;
import java.time.LocalDate;

public class Descoberta implements Serializable {

    private final int idDesc;
    private Missao missaoAssociada;
    private Habitante habResponsavel;
    private String tipo;
    private String descricao;
    private LocalDate data;

    // Método construtor
    public Descoberta(int idDesc, Missao missaoAssociada, Habitante habResponsavel, String tipo, String descricao, LocalDate data) {
        this.idDesc = idDesc;
        this.missaoAssociada = missaoAssociada;
        this.habResponsavel = habResponsavel;
        this.tipo = tipo;
        this.descricao = descricao;
        this.data = data;
    }

    // Métodos get e set   
    public int getIdDesc() {
        return idDesc;
    }

    public Missao getMissaoAssociada() {
        return missaoAssociada;
    }

    public Habitante getHabResponsavel() {
        return habResponsavel;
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
