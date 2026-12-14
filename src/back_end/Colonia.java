package back_end;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Colonia implements Serializable {
    
    private static int contadorId = 1;
    private final int idColonia;
    private String nomeColonia;
    private String planeta;
    private int missoesConcluidas;
    private final List<Habitante> listaHabitantes;
    private final List<Gestor> listaGestores;
    private final List<Missao> listaMissoes;

    public Colonia(int idColonia, String nomeColonia, String planeta) {
        this.idColonia = idColonia;
        this.nomeColonia = nomeColonia;
        this.planeta = planeta;
        this.missoesConcluidas = 0;
        this.listaHabitantes = new ArrayList<>();
        this.listaGestores = new ArrayList<>();
        this.listaMissoes = new ArrayList<>();
    }

    // Métodos get e set
    public int getIdColonia() {
        return idColonia;
    }

    public String getNomeColonia() {
        return nomeColonia;
    }

    public String getPlaneta() {
        return planeta;
    }

    public int getMissoesConcluidas() {
        return missoesConcluidas;
    }

    public List<Habitante> getListaHabitantes() {
        return listaHabitantes;
    }

    public List<Gestor> getListaGestores() {
        return listaGestores;
    }

    public List<Missao> getListaMissoes() {
        return listaMissoes;
    }

    public void setNomeColonia(String nomeColonia) throws SistemaException {
        if(nomeColonia == null)
            throw new SistemaException("O Nome da Colonia é obrigatório!\n");
        this.nomeColonia = nomeColonia;
    }

    public void setPlaneta(String planeta) throws SistemaException {
        if(planeta == null)
            throw new SistemaException("O Planeta é obrigatório!\n");
        this.planeta = planeta;
    }

    public void setMissoesConcluidas(int missoesConcluidas) {
        this.missoesConcluidas = missoesConcluidas;
    }

    // Outros métodos
    public static void atualizarContadorId(int proximoNumero) {
        if (proximoNumero > contadorId) {
            contadorId = proximoNumero;
        }
    }
    
    public void adicionarHabitante(Habitante h) { 
    
    }
    
    
    public String getInformacao() {
        return String.format("Colónia #%d: %s | Planeta: %s | Habitantes: %d | Gestores: %d | Missões concluídas: %d",
                idColonia, nomeColonia, planeta, listaHabitantes.size(), listaGestores.size(), getMissoesConcluidas());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) 
            return true;
        if (!(o instanceof Colonia outra)) 
            return false;
        return idColonia == outra.idColonia
                || (nomeColonia.equalsIgnoreCase(outra.nomeColonia) && planeta.equalsIgnoreCase(outra.planeta));
    }

    @Override
    public int hashCode() {
        return Objects.hash(idColonia, nomeColonia.toLowerCase(), planeta.toLowerCase());
    }
}
