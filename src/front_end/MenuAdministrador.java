package front_end;

import back_end.Administrador;
import back_end.Colonia;
import back_end.Gestor;
import back_end.Habitante;
import back_end.Missao;
import back_end.NaoEncontradoException;
import back_end.Sistema;
import back_end.SistemaException;
import java.util.List;

/*
gere habitantes, gestores e colónias e monitoriza o sistema
não tem regras, manda tudo para o sistema
*/

public class MenuAdministrador {

    private final Sistema sistema;
    private final Consola consola;
    private final Administrador admin;

    public MenuAdministrador(Sistema sistema, Consola consola, Administrador admin) {
        this.sistema = sistema;
        this.consola = consola;
        this.admin = admin;
    }

    public void executar() {
        String opcoesAdministrador[] = {
            "Adicionar / Remover habitantes e gestores",
            "Criar e Gerir colónias",
            "Monitorizar estatísticas e progresso das missões",
            "Terminar sessão"
        };

        int opcao;
        do {
            consola.escrever("\nMenu Administrador");
            opcao = consola.lerInteiro(opcoesAdministrador);

            switch (opcao) {
                case 1:
                    gerirHabGest();
                    break;
                case 2:
                    gerirColonias();
                    break;
                case 3:
                    monitorizarMissoes();
                    break;
            }
        } while (opcao != opcoesAdministrador.length);
    }

    private void gerirHabGest() {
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
        do {
            consola.escrever("\nGerir Habitantes e Gestores");
            opcao = consola.lerInteiro(opcoesHabGest);

            switch (opcao) {
                case 1:
                    listarHabitantes();
                    break;
                case 2:
                    adicionarHabitante();
                    break;
                case 3:
                    removerHabitante();
                    break;
                case 4:
                    listarGestores();
                    break;
                case 5:
                    adicionarGestor();
                    break;
                case 6:
                    removerGestor();
                    break;
            }
        } while (opcao != opcoesHabGest.length);
    }

    private void gerirColonias() {
        String[] opcoesColonias = {
            "Listar colónias",
            "Criar colónia",
            "Editar colónia",
            "Remover colónia",
            "Sair"
        };

        int opcao;
        do {
            consola.escrever("\nGerir Colónias");
            opcao = consola.lerInteiro(opcoesColonias);

            switch (opcao) {
                case 1:
                    listarColonia();
                    break;
                case 2:
                    criarColonia();
                    break;
                case 3:
                    editarColonia();
                    break;
                case 4:
                    removerColonia();
                    break;
            }
        } while (opcao != opcoesColonias.length);
    }

    //devolve false caso não haja nada para listar
    private boolean listarHabitantes() {
        List<Habitante> habitantes = sistema.getHabitantes();
        if (habitantes.isEmpty()) {
            consola.escrever("Ainda não existem habitantes.");
            return false;
        }
        consola.escrever("\nHabitantes: ");
        for (Habitante h : habitantes) {
            consola.escrever(" " + h);
        }
        return true;
    }

    private void adicionarHabitante() {
        if (sistema.getColonias().isEmpty()) {
            consola.escrever("É preciso criar uma colónia primeiro.");
            return;
        }

        listarColonia();
        int idColonia = consola.lerInteiro("Id da colónia do novo habitante (0 para cancelar): ");
        if (idColonia == 0) {
            return;
        }

        Colonia colonia;
        try {
            colonia = sistema.procurarColonia(idColonia);
        } catch (NaoEncontradoException e) {
            consola.escreverErro("Erro: " + e.getMessage());
            return;
        }

        consola.escrever("Tipo de Habitante: ");
        int tipo = consola.lerInteiro(new String[]{"Cientista", "Engenheiro", "Explorador"});

        String nome = consola.lerString("Nome: ");
        String email = consola.lerString("Email: ");
        String password = consola.lerString("Password (min 4 caracteres): ");

        try {
            Habitante h;
            if (tipo == 1) { //cada tipo pede o seu dado específico
                String area = consola.lerString("Área científica: ");
                h = sistema.registarCientista(nome, email, password, area, colonia);
            } else if (tipo == 2) {
                String especialidade = consola.lerString("Especialidade Técnica: ");
                h = sistema.registarEngenheiro(nome, email, password, especialidade, colonia);
            } else {
                h = sistema.registarExplorador(nome, email, password, colonia);
            }
            consola.escrever("Habitante registado: " + h);
        } catch (SistemaException e) {
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }

    private void removerHabitante() {
        if(!listarHabitantes())
                return;
        
        int id = consola.lerInteiro("Id do habitante a remover (0 para cancelar): ");
        if (id == 0) {
            return;
        }

        try {
            Habitante h = sistema.procurarHabitante(id);
            sistema.removerHabitante(h);
            consola.escrever("Habitante removido.");
        } catch (NaoEncontradoException e) {
            consola.escrever("Id inválido: " + e.getMessage());
        } catch (SistemaException e) {
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }

    private boolean listarGestores() {
        List<Gestor> gestores = sistema.getGestores();
        if (gestores.isEmpty()) {
            consola.escrever("Ainda não existem gestores.");
            return false;
        }
        consola.escrever("\nGestores: ");
        for (Gestor g : gestores) {
            consola.escrever(" " + g);
        }
        return true;
    }
    
    private void adicionarGestor() {
        if (sistema.getColonias().isEmpty()) {
            consola.escrever("É preciso criar uma colónia primeiro.");
            return;
        }

        if(!listarColonia())
            return;
        
        int idColonia = consola.lerInteiro("Id da colónia do novo gestor (0 para cancelar): ");
        if (idColonia == 0) {
            return;
        }

        Colonia colonia;
        try {
            colonia = sistema.procurarColonia(idColonia);
        } catch (NaoEncontradoException e) {
            consola.escreverErro("Erro: " + e.getMessage());
            return;
        }

        String nome = consola.lerString("Nome: ");
        String email = consola.lerString("Email: ");
        String password = consola.lerString("Password (min 4 caracteres): ");

        try {
            sistema.registarGestor(nome, email, password, colonia);
            consola.escrever("Gestor registado.");
        } catch (SistemaException e) {
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }

    private void removerGestor() {
        if(!listarGestores())
            return;
        
        int id = consola.lerInteiro("Id do gestor a remover (0 para cancelar): ");
        if (id == 0) {
            return;
        }

        try {
            Gestor g = sistema.procurarGestor(id);
            sistema.removerGestor(g);
            consola.escrever("Gestor removido.");
        } catch (NaoEncontradoException e) {
            consola.escreverErro("Id inválido: " + e.getMessage());
        } catch (SistemaException e) {
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }

    private boolean listarColonia() {
        List<Colonia> colonias = sistema.getColonias();
        if (colonias.isEmpty()) {
            consola.escrever("Ainda não existem colónias.");
            return false;
        }
        consola.escrever("\nColónias: ");
        for (Colonia c : colonias) {
            consola.escrever(" " + c.getInformacao());
        }
        return true;
    }

    private void criarColonia() {
        String nome = consola.lerString("Nome da colónia: ");
        String planeta = consola.lerString("Planeta: ");

        try {
            sistema.registarColonia(nome, planeta);
            consola.escrever("Colónia criada.");
        } catch (SistemaException e) {
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }

    private void editarColonia() {
        if(!listarColonia())
            return;
        
        int id = consola.lerInteiro("Id da colónia que quer editar (0 para cancelar): ");
        if (id == 0) {
            return;
        }

        try {
            Colonia c = sistema.procurarColonia(id);
            String nome = consola.lerString("Novo nome: ");
            String planeta = consola.lerString("Novo planeta: ");
            sistema.editarColonia(c, nome, planeta);
            consola.escrever("Colónia atualizada: " + c.getInformacao());
        } catch (NaoEncontradoException e) {
            consola.escreverErro("Id inválido: " + e.getMessage());
        } catch (SistemaException e) {
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }

    private void removerColonia() {
        if(!listarColonia())
            return;
        
        int id = consola.lerInteiro("Id da colónia a remover (0 para cancelar): ");
        if (id == 0) {
            return;
        }

        try {
            Colonia c = sistema.procurarColonia(id);
            sistema.removerColonia(c);
            consola.escrever("Colónia removida.");
        } catch (NaoEncontradoException e) {
            consola.escreverErro("Id inválido: " + e.getMessage());
        } catch (SistemaException e) {
            consola.escreverErro("Erro: " + e.getMessage());
        }
    }

    private void monitorizarMissoes() {
        consola.escrever("Colónias: " + sistema.getColonias().size());
        consola.escrever("Habitantes: " + sistema.getHabitantes().size());
        consola.escrever("Gestores: " + sistema.getGestores().size());
        consola.escrever("Missões: " + sistema.getMissoes().size());
        consola.escrever("Descobertas: " + sistema.getDescobertas().size());

        consola.escrever("\nPor colónia: ");
        for (Colonia c : sistema.getColonias()) {
            consola.escrever(" " + c.getInformacao());
        }

        consola.escrever("Missões: ");
        List<Missao> missoes = sistema.getMissoes();
        if (missoes.isEmpty()) {
            consola.escrever(" (nenhuma)");
        }

        for (Missao m : missoes) {
            consola.escrever(" " + m.getInformacao());
        }
    }
   
}
