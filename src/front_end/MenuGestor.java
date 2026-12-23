package front_end;

import back_end.Colonia;
import back_end.Descoberta;
import back_end.Gestor;
import back_end.Habitante;
import back_end.Missao;
import back_end.NaoEncontradoException;
import back_end.Sistema;
import back_end.SistemaException;
import java.time.LocalDate;
import java.util.List;

/*
cria e gere missoes(equipa, inicio, conclusao)
regista descobertas e acompanha o progresso
gestor só vê as suas missões
*/

public class MenuGestor {

    private final Sistema sistema;
    private final Consola consola;
    private final Gestor gestor;
    
    //Método construtor
    public MenuGestor(Sistema sistema, Consola consola, Gestor gestor) {
        this.sistema = sistema;
        this.consola = consola;
        this.gestor = gestor;
    }
    
    //Menu principal
    public void executar() {
        String opcoesGestor[] = {
            "Criar e gerir missões (adicionar / remover participantes)",
            "Registar descobertas",
            "Acompanhar progresso e estado das missões",
            "Terminar sessão"
        };

        int opcao;
        do {
            consola.escrever("\nMenu Gestor");
            opcao = consola.lerInteiro(opcoesGestor);

            switch (opcao) {
                case 1:
                    gerirMissoes();
                    break;
                case 2:
                    registarDescobertas();
                    break;
                case 3:
                    acompanharMissoes();
                    break;
            }
        } while (opcao != opcoesGestor.length);
    }
    
    //Submenu
    private void gerirMissoes() {
        String[] opcoesMissoes = {
            "Criar missão",
            "Adicionar participante",
            "Remover participante",
            "Iniciar missão",
            "Concluir missão",
            "Voltar"
        };

        int opcao;
        do {
            consola.escrever("\nGerir Missões");
            opcao = consola.lerInteiro(opcoesMissoes);

            switch (opcao) {
                case 1:
                    criarMissao();
                    break;
                case 2:
                    adicionarParticipante();
                    break;
                case 3:
                    removerParticipante();
                    break;
                case 4:
                    iniciarMissao();
                    break;
                case 5:
                    concluirMissao();
                    break;
            }
        } while (opcao != opcoesMissoes.length);
    }
    
    //regista uma nova missão associada ao gestor atual
    private void criarMissao() {
        //pede os dados básicos sobre a missão
        String designacao = consola.lerString("Designação da missão: ");
        String objetivo = consola.lerString("Objetivo: ");

        try {
            Missao m = sistema.registarMissao(designacao, objetivo, gestor);
            consola.escrever("Missão criada: " + m.getInformacao());
        } catch (SistemaException e) {
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }
    
    //método auxiliar: lista as missões do gestor e devolve a escolhida. Devolve null se não há missões, se cancelar (0) ou se o id for inválido.
    //lista as missões do gestor
    private Missao escolherMissaoGestor() {
        List<Missao> missoes = gestor.getMissoesSupervisionadas();
        //evita pedir id quando não há missões
        if (missoes.isEmpty()) {
            consola.escrever("Ainda não supervisiona nenhuma missão.");
            return null;
        }
        for (Missao m : missoes) {
            consola.escrever(" " + m.getInformacao());
        }
        int id = consola.lerInteiro("Id da missão (0 para cancelar): ");
        if (id == 0) 
            return null;
        
        try {
            return sistema.procurarMissaoGestor(id, gestor);
        } catch (NaoEncontradoException e) {
            consola.escreverErro("Erro: " + e.getMessage());
            return null;
        }
    }

    //adiciona um habitante da colónia do gestor à equipa da missão escolhida
    private void adicionarParticipante() {
        Missao m = escolherMissaoGestor();
        if(m == null)
            return;
        
        try{
            Colonia colonia = sistema.getColoniaGestor(gestor); //descobre a colónia do gestor
            consola.escrever("\nHabitantes da colónia: ");
            for(Habitante h : colonia.getListaHabitantes()){
                consola.escrever(" " + h);
            }
            int id = consola.lerInteiro("Id do habitante a adicionar (0 para cancelar): ");
            if(id == 0)
                return;
            
            Habitante h = sistema.procurarHabitante(id);
            sistema.adicionarParticipante(m, h); //regras de estado/duplicado ficam no Sistema
            consola.escrever("Participante adicionado.");
        } catch (SistemaException e){
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }
    
    //remove um participante da equipa da missão
    private void removerParticipante() {
        Missao m = escolherMissaoGestor();
        if(m == null)
            return;
        
        consola.escrever("\nEquipa: ");
        for(Habitante h : m.getEquipaParticipantes()){
            consola.escrever(" " + h);
        }
        int id = consola.lerInteiro("Id do participante a remover (0 para cancelar): ");
        if(id == 0)
            return;
        
        try{
            Habitante h = sistema.procurarHabitante(id);
            sistema.removerParticipante(m, h);
            consola.escrever("Participante removido.");
        } catch(SistemaException e){
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }
    
    //transita a missão para EM_CURSO se cumprir as validações do Sistema
    private void iniciarMissao() {
        Missao m = escolherMissaoGestor();
        if(m == null)
            return;
        
        try{
            sistema.iniciarMissao(m);
            consola.escrever("Missão iniciada: " + m.getInformacao());
        } catch(SistemaException e){
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }
    
    //transita a missão para CONCLUIDA se cumprir as validações do Sistema
    private void concluirMissao() {
        Missao m = escolherMissaoGestor();
        if(m == null)
            return;
        
        try{
            sistema.concluirMissao(m);
            consola.escrever("Missao concluída: " + m.getInformacao());
        }catch(SistemaException e){
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }
    
    //regista uma descoberta atribuída a um habitante da equipa da missão
    private void registarDescobertas() {
        Missao m = escolherMissaoGestor();
        if(m == null)
            return;
        
        consola.escrever("\nEquipa: ");
        for(Habitante h : m.getEquipaParticipantes()){
            consola.escrever(" " + h);
        }
        
        int id = consola.lerInteiro("Id do habitante responsável (0 para cancelar): ");
        if(id == 0)
            return;
        
        String tipo = consola.lerString("Tipo de descoberta: ");
        String descricao = consola.lerString("Descricao: ");
        LocalDate data = consola.lerData("Data (aaaa-mm-dd): ");
        
        try{
            Habitante responsavel = sistema.procurarHabitante(id);
            Descoberta d = sistema.registarDescoberta(m, responsavel, tipo, descricao, data);
            consola.escrever("Descoberta registada: " + d.getInformacao());
        } catch(SistemaException e){
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }
    
    //lista missões com contagem de descobertas e permite consultar equipa e descobertas de uma missão.
    private void acompanharMissoes() {
        List<Missao> missoes = gestor.getMissoesSupervisionadas();
        if (missoes.isEmpty()) {
            consola.escrever("Ainda não há missões supervisionadas.");
            return;
        }
        consola.escrever("\nMissões supervisionadas: " + gestor.getNumMissoesSupervisionadas());
        for (Missao m : missoes) {
            consola.escrever(" " + m.getInformacao() + " Descobertas: " + sistema.getDescobertasDaMissao(m).size());
        }

        int id = consola.lerInteiro("Id da missão para ver detalhes (0 para voltar): ");
        if (id == 0) {
            return;
        }

        try {
            Missao m = sistema.procurarMissaoGestor(id, gestor);
            consola.escrever("\nEquipa: ");
            for (Habitante h : m.getEquipaParticipantes()){
                consola.escrever(" " + h);
            }
            consola.escrever("Descobertas: ");
            for(Descoberta d : sistema.getDescobertasDaMissao(m)){
                consola.escrever(" " + d.getInformacao());
            }
        } catch(SistemaException e){
            consola.escrever("Erro: " + e.getMessage());
        }
    }
}
