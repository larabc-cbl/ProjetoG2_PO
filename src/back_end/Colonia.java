package back_end;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/*
colónia humana num planeta
agrupa os habitantes, os gestores e as missões
o id é gerado pelo Sistema (mapa id - colonia)
o número de missões concluídas é calculado
*/

public class Colonia implements Serializable {
    
    private final int idColonia;
    private String nomeColonia;
    private String planeta;
    private int missoesConcluidas;
    private final List<Habitante> listaHabitantes;
    private final List<Gestor> listaGestores;
    private final List<Missao> listaMissoes;

    public Colonia(int idColonia, String nomeColonia, String planeta) throws SistemaException {
        this.idColonia = idColonia;
        setNomeColonia(nomeColonia);
        setPlaneta(planeta);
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
        int totalMC = 0;
        for(Missao m : listaMissoes){
            if(m.getEstadoMissao() == Estado.CONCLUIDA)
                totalMC++;
        }
        return totalMC;
    }

    public final void setNomeColonia(String nomeColonia) throws SistemaException{
        if(nomeColonia == null || nomeColonia.isBlank()){
            throw new SistemaException("O nome da colónia é obrigatótio.");
        }
        this.nomeColonia = nomeColonia;
    }
    
    public final void setPlaneta(String planeta) throws SistemaException{
        if(planeta == null || planeta.isBlank()){
            throw new SistemaException("O planetaa é obrigatótio.");
        }
        this.planeta = planeta;
    }

    public void setMissoesConcluidas(int missoesConcluidas) {
        this.missoesConcluidas = missoesConcluidas;
    }

    // Outros métodos - só void pq só o Sistema os chama
    void adicionarHabitante(Habitante h) { 
        if(h != null && !listaHabitantes.contains(h))
            listaHabitantes.add(h);
    }
    
    void removerHabitante(Habitante h){
        listaHabitantes.remove(h);
    }
    
    void adicionarHabitante(Gestor g) { 
        if(g != null && !listaGestores.contains(g))
            listaGestores.add(g);
    }
    
    void removerGestor(Gestor g){
        listaGestores.remove(g);
    }
    
     void adicionarGestor(Gestor g) {
        if(g != null && !listaGestores.contains(g))
            listaGestores.add(g);
    }
    
    void adicionarMissao(Missao m){
        if(m != null && !listaMissoes.contains(m))
            listaMissoes.add(m);
    }
    
    public String getInformacao() {
        return String.format("Colónia %d: %s | Planeta: %s | Habitantes: %d | Gestores: %d | Missões concluídas: %d",
                idColonia, nomeColonia, planeta, listaHabitantes.size(), listaGestores.size(), getMissoesConcluidas());
    }
    
    public List<Gestor> getListaGestores() {
        return listaGestores;
    }

    public List<Missao> getListaMissoes() {
        return listaMissoes;
    }
    
    public List<Habitante> getListaHabitantes() {
        return listaHabitantes;
    }
    
    
    //igualdade só pelo id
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
