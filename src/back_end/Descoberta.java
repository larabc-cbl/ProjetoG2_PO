package back_end;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/*
descoberta feita durante uma missão por um habitante
liga a missão e o habitante responsável (associacao entre objetos)
*/

public class Descoberta implements Serializable {
    
    private final int idDesc;
    private final Missao missaoAssociada;
    private final Habitante habResponsavel;
    private String tipo;
    private String descricao;
    private LocalDate data;

    // Método construtor
    public Descoberta(int idDesc, Missao missaoAssociada, Habitante habResponsavel, String tipo, String descricao, LocalDate data) throws SistemaException {
        this.idDesc = idDesc;
        this.missaoAssociada = missaoAssociada;
        this.habResponsavel = habResponsavel;
        setTipo(tipo);
        setDescricao(descricao);
        setData(data);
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

    // Valida que o tipo não é nulo nem vazio
    public final void setTipo(String tipo) throws SistemaException {
        if(tipo == null || tipo.isBlank())
            throw new SistemaException("O tipo de descoberta é obrigatória!\n");
        this.tipo = tipo;
    }

    // Valida que a descrição não é nula nem vazia
    public final void setDescricao(String descricao) throws SistemaException {
        if(descricao == null || descricao.isBlank())
            throw new SistemaException("A descricao é obrigatória!\n");
        this.descricao = descricao;
    }

    // Valida que a data não é nula
    public final void setData(LocalDate data) throws SistemaException {
        if(data == null)
            throw new SistemaException("A data é obrigatória!\n");
        this.data = data;
    }

    // Outros métodos
    public String getInformacao() {
        return String.format("Descoberta %d (%s) [%s] | Missão: %s | Responsável: %s | %s",
                idDesc, data, tipo, missaoAssociada.getDesignacao(), habResponsavel.getNome(), descricao);
    }
    
    
    //Se dois objetos são iguais segundo o equals, têm de ter o mesmo hasCode. se isso falhar, um HashMap pode não encontrar o objeto mesmo que ele exista 
    //usa o idDesc (imutável), alinhada com equals e com o mapa de descobertas do Sistema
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
    
    @Override
    public String toString(){
        return getInformacao();
    }
}
