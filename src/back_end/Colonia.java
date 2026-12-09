package back_end;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Colonia implements Serializable {

    private final int idColonia;
    private String nomeColonia;
    private String planeta;
    private int missoesConcluidas;
    private List<Habitante> arrayHabitantes;
    private List<Gestor> arrayGestores;
    private List<Missao> arrayMissoes;

    public Colonia(int idColonia, String nomeColonia, String planeta) {
        this.idColonia = idColonia;
        this.nomeColonia = nomeColonia;
        this.planeta = planeta;
        this.missoesConcluidas = 0;
        this.arrayHabitantes = new ArrayList<>();
        this.arrayGestores = new ArrayList<>();
        this.arrayMissoes = new ArrayList<>();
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

    public List<Habitante> getHabitantes() {
        return arrayHabitantes;
    }

    public List<Gestor> getGestores() {
        return arrayGestores;
    }

    public List<Missao> getMissoes() {
        return arrayMissoes;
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
