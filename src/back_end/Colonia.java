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
    private final List<Habitante> listaHabitantes;
    private final List<Gestor> listaGestores;
    private final List<Missao> listaMissoes;

    public Colonia(int idColonia, String nomeColonia, String planeta) throws SistemaException {
        this.idColonia = idColonia;
        setNomeColonia(nomeColonia);
        setPlaneta(planeta);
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

    
    //percorre as missões da colónia e conta as que estão CONCLUIDA
    public int getMissoesConcluidas() {
        int totalMC = 0;
        for(Missao m : listaMissoes){
            if(m.getEstadoMissao() == Estado.CONCLUIDA)
                totalMC++;
        }
        return totalMC;
    }

    
    //valida que o nome não é nulo nem vazio. É final porque o construtor a chama
    public final void setNomeColonia(String nomeColonia) throws SistemaException{
        if(nomeColonia == null || nomeColonia.isBlank()){
            throw new SistemaException("O nome da colónia é obrigatório.");
        }
        this.nomeColonia = nomeColonia;
    }
    
    //valida que o planeta não é nulo nem vazio. É final porque o construtor a chama
    public final void setPlaneta(String planeta) throws SistemaException{
        if(planeta == null || planeta.isBlank()){
            throw new SistemaException("O planeta é obrigatório.");
        }
        this.planeta = planeta;
    }

    // Outros métodos - só void pq só o Sistema os chama
    
    //não adiciona null nem repetidos
    void adicionarHabitante(Habitante h) { 
        if(h != null && !listaHabitantes.contains(h))
            listaHabitantes.add(h);
    }
    
    //tira o habitante da lista da colónia
    void removerHabitante(Habitante h){
        listaHabitantes.remove(h);
    }
    
    //tira o gestor da lista da colónia
    void removerGestor(Gestor g){
        listaGestores.remove(g);
    }
    
    //Junta um gestor à colónia (sem repetidos)
    void adicionarGestor(Gestor g) {
        if(g != null && !listaGestores.contains(g))
            listaGestores.add(g);
    }
    
    
    //junta uma missão à colónia (sem repetidas)
    void adicionarMissao(Missao m){
        if(m != null && !listaMissoes.contains(m))
            listaMissoes.add(m);
    }
    
    public String getInformacao() {
        return String.format("Colónia %d: %s | Planeta: %s | Habitantes: %d | Gestores: %d | Missões concluídas: %d",
                idColonia, nomeColonia, planeta, listaHabitantes.size(), listaGestores.size(), getMissoesConcluidas());
    }
    
    public List<Gestor> getListaGestores() {
        return new ArrayList<>(listaGestores);
    }

    //Devolve uma cópia da lista de missões
    public List<Missao> getListaMissoes() {
        return new ArrayList<>(listaMissoes);
    }
    
    //Devolve uma cópia da lista de habitantes
    public List<Habitante> getListaHabitantes() {
       return new ArrayList<>(listaHabitantes);
    }
    
    //Se dois objetos são iguais segundo o equals, têm de ter o mesmo hasCode. se isso falhar, um HashMap pode não encontrar o objeto mesmo que ele exista 
    //compara só o idColonia
    @Override
    public boolean equals(Object o) {
        if (this == o) 
            return true;
        if (!(o instanceof Colonia outra)) 
            return false;
        return idColonia == outra.idColonia;
    }
    
    //junta nomeColonia e planeta ao idColonia do método equals
    @Override
    public int hashCode() {
        return Objects.hash(idColonia, nomeColonia.toLowerCase(), planeta.toLowerCase());
    }
}
