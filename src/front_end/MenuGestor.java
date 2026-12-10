package front_end;

import back_end.Gestor;
import back_end.Sistema;

public class MenuGestor {

    private final Sistema sistema;
    private final Consola consola;
    private final Gestor gestor;

    public MenuGestor(Sistema sistema, Consola consola, Gestor gestor) {
        this.sistema = sistema;
        this.consola = consola;
        this.gestor = gestor;
    }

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

    private void criarMissao() {
    }

    private void adicionarParticipante() {
    }

    private void removerParticipante() {
    }

    private void iniciarMissao() {
    }

    private void concluirMissao() {
    }

    private void registarDescobertas() {
    }

    private void acompanharMissoes() {
    }

}
