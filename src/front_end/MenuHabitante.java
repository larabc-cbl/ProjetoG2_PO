package front_end;

import back_end.Habitante;
import back_end.Missao;
import back_end.Sistema;
import back_end.SistemaException;

public class MenuHabitante {

    private final Sistema sistema;
    private final Consola consola;
    private final Habitante habitante;

    public MenuHabitante(Sistema sistema, Consola consola, Habitante habitante) {
        this.sistema = sistema;
        this.consola = consola;
        this.habitante = habitante;
    }

    public void executar() {
        String opcoesHabitante[] = {
            "Ver / Editar dados pessoais",
            "Ver missões em que participa",
            "Consultar estatísticas pessoais",
            "Terminar sessão"
        };

        int opcao;
        do {
            consola.escrever("\nMenu Habitante");
            opcao = consola.lerInteiro(opcoesHabitante);

            switch (opcao) {
                case 1:
                    verEditarDados();
                    break;
                case 2:
                    verMissoes();
                    break;
                case 3:
                    verEstatisticas();
                    break;
            }
        } while (opcao != opcoesHabitante.length);
    }

    private void verEditarDados() {
        consola.escrever("\nDados atuais: " + habitante.toString());
        consola.escrever("Deseja editar dados?");
        if (consola.lerInteiro(new String[]{"Sim", "Não"}) == 2) {
            return;
        }

        String novoNome = consola.lerString("Novo nome: ");
        String novoEmail = consola.lerString("Novo email: ");

        try {
            habitante.setNome(novoNome);
            habitante.setEmail(novoEmail);
            consola.escrever("Dados atualizados: " + habitante.toString());
        } catch (SistemaException e) {
            consola.escrever("Erro ao atualizar dados: " + e.getMessage());
        }
    }

    private void verMissoes() {
        consola.escrever("\nMissões em que participa: ");
        boolean encontrou = false;
        for (Missao m : sistema.getMissoes()) {
            if (m.getEquipaParticipantes().contains(habitante)) {
                consola.escrever("ID Missão: " + m.getIdMissao()
                        + "Designacao: " + m.getDesignacao()
                        + "Estado: " + m.getEstadoMissao()
                        + "Objetivo: " + m.getObjetivo());
                encontrou = true;
            }
        }
        if (!encontrou) {
            consola.escrever("Ainda nao participa em nenhuma missão.");
        }
    }

    private void verEstatisticas() {
        consola.escrever("\nEstatísticas Pessoais");
        consola.escrever("Profissão: " + habitante.getProfissao());
        consola.escrever("Missões Realizadas: " + habitante.getMissoesRealizadas());
        consola.escrever("Descobertas Registadas: " + habitante.getDescobertasRegistadas());
    }

}
