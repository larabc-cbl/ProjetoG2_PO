package back_end;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class Descoberta implements Serializable {
    
    private static int contadorId = 1;
    private final int idDesc;
    private final Missao missaoAssociada;
    private final Habitante habResponsavel;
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

    public void setTipo(String tipo) throws SistemaException {
        if(tipo == null)
            throw new SistemaException("O Tipo de descoberta e obrigatoria!\n");
        this.tipo = tipo;
    }

    public void setDescricao(String descricao) throws SistemaException {
        if(descricao == null)
            throw new SistemaException("A Descricao e obrigatoria!\n");
        this.descricao = descricao;
    }

    public void setData(LocalDate data) throws SistemaException {
        if(data == null)
            throw new SistemaException("A Data e obrigatoria!\n");
        this.data = data;
    }

    // Outros métodos
    public static void atualizarContadorId(int proximoNumero) {
        if (proximoNumero > contadorId) {
            contadorId = proximoNumero;
        }
    }
    
    public String getInformacao() {
        return String.format("Descoberta #%d (%s) [%s] | Missão: %s | Responsável: %s | %s",
                idDesc, data, tipo, missaoAssociada.getDesignacao(), habResponsavel.getNome(), descricao);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) 
            return true;
        if (!(o instanceof Descoberta outra)) 
            return false;
        return idDesc == outra.idDesc;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDesc);
    }
}
