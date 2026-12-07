
package back_end;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class Sistema implements Serializable {
    private static final long serialVersionUID = 1L; //verificar o que é isto
    
    private MashMap<Utilizador> utilizadores; // Guarda Habitantes, Gestores e Administradores numa única lista polimórfica
    private List<Colonia> colonias;
    private <Missao> missoes;
    private <Descoberta> descobertas;
    
    public Sistema(){
        this.utilizadores = new ArrayList<>();
        this.colonias = new ArrayList<>();
        this.missoes = new ArrayList<>();
        this.descobertas = new ArrayList<>();
        
        this.utilizadores.add(new Administrador("Admin Principal", "admin@colonia.pt", "admin123"));
        // Administrador padrão para conseguires entrar na primeira vez que correres o programa
    }
    
    //metodos 
    metodo registo utilizadores 
            sempre que fizer registo aumentar id
    
    
    
    //getters das listas
    public List<Utilizador> getUtilizadores() { 
         return utilizadores; 
     }
    public List<Colonia> getColonias() {
        return colonias; 
    }
    public List<Missao> getMissoes() { 
        return missoes; 
    }
    public List<Descoberta> getDescobertas() {
        return descobertas; 
    }
    
}
