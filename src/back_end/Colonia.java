package back_end;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Colonia implements Serializable {

    private final int idColonia;
    private String nomeColonia;
    private String planeta;
    private int missoesConcluidas;
    private List<Habitante> habitantes;
    private List<Gestor> gestores;
    private List<Missao> missoes;
    
    
    
    // Método construtor
    public Colonia(String nomeColonia, String planeta) {
        setNomeColonia(nomeColonia);
        setPlaneta(planeta);
        this.habitantes = new List<>;
        this.gestores = new List<>;
        this.missoes = new List<>;
    }
    
    
    
    // Métodos get e set
    
    public String getNomeColonia() {
        return nomeColonia;
    }

    public String getPlaneta() {
        return planeta;
    }

    public int getMissoesConcluidas() {
        return missoesConcluidas;
    }

    public List<Habitante> getHabitantes() {
        return habitantes;
    }

    public List<Gestor> getGestores() {
        return gestores;
    }

    public List<Missao> getMissoes() {
        return missoes;
    }
    
    
    public void setNomeColonia(String nomeColonia) {
        this.nomeColonia = nomeColonia;
    }

    public void setPlaneta(String planeta) {
        this.planeta = planeta;
    }

    public void setMissoesConcluidas(int missoesConcluidas) {
        this.missoesConcluidas = missoesConcluidas;
    }
    
    
    
    // Outros métodos
    
    
    
    
    
    
    
}
