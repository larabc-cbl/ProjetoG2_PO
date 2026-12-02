
package front_end;

import back_end.Utilizador;
import back_end.Habitante;
import back_end.Gestor;
import back_end.Administrador;

public class Aplicacao {
    private Sistema sistema = new Sistema();
    private final Consola consola = new Consola();
    private Utilizador utilizadorLogado = null;
   
    public static void main(String[] args) {
        new Aplicacao().iniciar();
    }
    public void iniciar(){
        String opcoesMenu[] = {
            "Autenticar utilizador",
            "Guardar e Sair"
        };
    }
    
    //menus
    private void menuHabitante(Habitante h){
        String opcoesHabitante[] = {
            "Ver / Editar dados pessoais",
            "Ver missões em que participa",
            "Consultar estatísticas pessoais",
            "Terminar sessão"
        };
        
        int opcao;
        do{
            consola.escrever("\nMenu Habitante");
            opcao = consola.lerInteiro(opcoesHabitante);
            
            switch(opcao){
                case 1: verEditarDados(h);
                        break;
                case 2: verMissoes(h);
                        break;
                case 3: verEstatisticas(h);
                        break;
            }
        }while (opcao != opcoesHabitante.length);
    }    
    
    private void menuGestor(Gestor g){
        String opcoesGestor[] = {
            "Criar e gerir missões (adicionar / remover participantes)",
            "Registar descobertas",
            "Acompanhar progresso e estado das missões",
            "Terminar sessão"
        };
        
        int opcao;
        do{
            consola.escrever("\nMenu Gestor");
            opcao = consola.lerInteiro(opcoesGestor);
            
            switch(opcao){
                case 1: gerirMissoes(g);
                        break;
                case 2: registarDescobertas(g);
                        break;
                case 3: acompanharMissoes(g);
                        break;
            }
        }while (opcao != opcoesGestor.length);
    }

    private void menuAdministrador(){
        String opcoesAdministrador[] = {
            "Adicionar / Remover habitantes e gestores",
            "Criar e gerir colónias",
            "Monitorizar estatísticas e progresso das missões",
            "Terminsar sessão"
        };
        
        int opcao;
        do{
            consola.escrever("\nMenu Administrador");
            opcao = consola.lerInteiro(opcoesAdministrador);
            
            switch(opcao){
                case 1: gerirHabGest();
                        break;
                case 2: gerirColonias();
                        break;
                case 3: monitorizarMissoes();
                        break;
            }
        }while (opcao != opcoesAdministrador.length);
    }
    
    //submenus
    private void gerirMissoes(Gestor g){
        String[] opcoesMissoes = {
            "Criar missão", 
            "Adicionar participante", 
            "Remover participante",
            "Iniciar missão", 
            "Concluir missão", 
            "Sair"
        };
        
        int opcao;
        do{
            consola.escrever("\nGerir Missões");
            opcao = consola.lerInteiro(opcoesMissoes);
            
            switch(opcao){
                case 1: criarMissao(g);
                        break;
                case 2: adicionarParticipante(g);
                        break;
                case 3: removerParticipante(g);
                        break;
                case 4: iniciarMissao(g);
                        break;
                case 5: concluirMissao(g);
                        break;
            }
        } while(opcao != opcoesMissoes.length);
    }
    
    private void gerirHabGest(){
        String[] opcoesHabGest = {
            "Listar habitantes", 
            "Adicionar habitante", 
            "Remover habitante",
            "Listar gestor", 
            "Adicionar gestor", 
            "Remover gestor",
            "Sair"
        };
        
        int opcao;
        do{
            consola.escrever("\nGerir Habitantes e Gestores");
            opcao = consola.lerInteiro(opcoesHabGest);
            
            switch(opcao){
                case 1: listarHabitantes();
                        break;
                case 2: adicionarHabitante();
                        break;
                case 3: removerHabitante();
                        break;
                case 4: listarGestores();
                        break;
                case 5: adicionarGestor();
                        break;
                case 6: removerGestor();
                        break;
            }
        } while(opcao != opcoesHabGest.length);
    }
        
    private void gerirColonias(){
        String[] opcoesColonias = {
            "Listar colónias", 
            "Criar colónia", 
            "Editar colónia",
            "Remover colónia",  
            "Sair"
        };
        
        int opcao;
        do{
            consola.escrever("\nGerir Colónias");
            opcao = consola.lerInteiro(opcoesColonias);
            
            switch(opcao){
                case 1: listarColonia();
                        break;
                case 2: criarColonia();
                        break;
                case 3: editarColonia();
                        break;
                case 4: removerColonia();
                        break;
            }
        } while(opcao != opcoesColonias.length);
    }        

    //metodos
    private void verEditarDados(Habitante h) {
        consola.escrever(h.toString());
        consola.escrever("Editar dados?");
        if(consola.lerInteiro(new String[] {"Sim", "Não"}) == 2){
            return;
        }
        
        String nome = consola.lerString("Novo nome:");
        String email = consola.lerString("Novo email:");
        
        try{
            sistema.atualizarHabitante(h, nome, email);
            consola.escrever("Dados Atualizados");
            consola.escrever(h.toString());
        } catch(NegocioException e){ //esta conforme o que o claude fez,depois ver como alterar
            consola.escreverErro("Erro: " + e.getMessage());
        } 
    }

    private void verMissoes(Habitante h) {
    }

    private void verEstatisticas(Habitante h) {
    }

    private void registarDescobertas(Gestor g) {
    }

    private void acompanharMissoes(Gestor g) {
    }

    private void monitorizarMissoes() {
    }

    private void criarMissao(Gestor g) {
    }

    private void adicionarParticipante(Gestor g) {
    }

    private void removerParticipante(Gestor g) {
    }

    private void iniciarMissao(Gestor g) {
    }

    private void concluirMissao(Gestor g) {
    }

    private void listarHabitantes() {
    }

    private void adicionarHabitante() {
    }

    private void removerHabitante() {
    }

    private void listarGestores() {
    }

    private void adicionarGestor() {
    }

    private void removerGestor() {
    }

    private void listarColonia() {
    }

    private void criarColonia() {
    }

    private void editarColonia() {
    }

    private void removerColonia() {
    }

    
}
