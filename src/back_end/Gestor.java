
package back_end;

import java.util.ArrayList;
import java.util.List;

public class Gestor extends Utilizador {
    private String missao;
    private int missoesSupervisionadas;
   
    // Método construtor
    public Gestor(String nome, String email, String passaword){
        super(nome, email, password);
        this.missoesSupervisionadas = 0;
    }
   
    // Métodos get e set
    public int getMissoesSupervisionadas() {
        return missoesSupervisionadas;
    }

    public void setMissoesSupervisionadas(int missoesSupervisionadas) {
        this.missoesSupervisionadas = missoesSupervisionadas;
    }
    
    // Outros métodos
    public void criarMissao() {
       
    }
   
    public String atualizarMissao() {
        
    }
    
    
    
    @Override
    public String toString() {
       return "MissoesSupervisionadas:" + missoesSupervisionadas;    
    }
}
