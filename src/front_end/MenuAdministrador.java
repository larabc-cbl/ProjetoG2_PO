package front_end;

import back_end.Administrador;
import back_end.Sistema;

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
            "Criar e gerir colónias",
            "Monitorizar estatísticas e progresso das missões",
            "Terminsar sessão"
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

    private void monitorizarMissoes() {
    }
}
