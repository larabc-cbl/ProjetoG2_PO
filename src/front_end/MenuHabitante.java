package front_end;

import back_end.Descoberta;
import back_end.Habitante;
import back_end.Missao;
import back_end.Sistema;
import back_end.SistemaException;

/*
cientista, engenheiro ou explorador
só faz perguntas e mostra resultados, regras no sistema
*/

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
        consola.escrever("\nDados atuais: " + habitante.toString()); //ver a que esta no chat e perguntar pa mudou
        consola.escrever("Deseja editar dados?");
        if (consola.lerInteiro(new String[]{"Sim", "Não"}) == 2) {
            return;
        }

        String novoNome = consola.lerString("Novo nome: ");
        String novoEmail = consola.lerString("Novo email: ");

        try { //ver a que esta no chat e perguntar pa mudou
            habitante.setNome(novoNome);
            habitante.setEmail(novoEmail);
            consola.escrever("Dados atualizados: " + habitante.toString());
        } catch (SistemaException e) {
            consola.escrever("Erro ao atualizar dados: " + e.getMessage());
        }
    }

    private void verMissoes() {
        if(habitante.getMissoes().isEmpty()){
            consola.escrever("Ainda não participa em nenhuma missão.");
            return;
        }
        consola.escrever("\nMissões em que participa: ");
        for (Missao m : sistema.getMissoes()) {
            consola.escrever(" " + m.getInformacao());
        }
    }

    private void verEstatisticas() {
        consola.escrever("\nEstatísticas Pessoais");
        consola.escrever("Profissão: " + habitante.getProfissao());
        consola.escrever("Missões Realizadas: " + habitante.getMissoesRealizadas());
        consola.escrever("Descobertas Registadas: " + habitante.getDescobertasRegistadas());
        for(Descoberta d : habitante.getDescobertas()){ //perguntar o que isto faz
            consola.escrever(" - " + d.getInformacao());
        }
    }

}
