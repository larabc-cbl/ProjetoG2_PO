package front_end;

import back_end.Habitante;
import back_end.Gestor;
import back_end.Administrador;
import back_end.Autenticavel;
import back_end.Sistema;
import back_end.SistemaException;
import java.io.IOException;

/*
Ponto de entrada do programa - tem o main e o menu principal
ao arrancar tenta carregar o estado gravado em ficheiro, se não existir cria um sistema novo
depois do login, abre o menu consoante o tipo do utilizador
*/

public class Aplicacao {

    private static final String FICHEIRO_DADOS = "sistema_colonias.dat";
    private final Sistema sistema;
    private final Consola consola;
    
    //Método construtor
    //Cria a Consola e carrega o Sistema
    public Aplicacao() {
        this.consola = new Consola();
        this.sistema = carregarSistemaInicial();
    }
    
    //Main
    public static void main(String[] args) {
        new Aplicacao().iniciar();
    }
    
    //Tenta ler o Sistema do ficheiro. 
    //Se não existir (ou falhar a leitura), cria um Sistema novo com o administrador inicial.
    private Sistema carregarSistemaInicial() {
        try {
            return Sistema.carregar(FICHEIRO_DADOS);
        } catch (IOException | ClassNotFoundException e) {
            consola.escrever("Sem dados anteriores guardados. A iniciar novo sistema.");
            try {
                return new Sistema();
            } catch (SistemaException ex) {
                consola.escreverErro("Erro crítico ao inicializar o sistema: " + ex.getMessage());
                throw new IllegalStateException(ex);
            }
        }
    }
    
    //Menu principal. Serve para autenticar ou guardar e sair. 
    //Repete até o utilizador escolher a última opção.
    public void iniciar() {
        String opcoesMenu[] = {
            "Autenticar utilizador",
            "Guardar e Sair"
        };

        int opcao;
        do {
            consola.escrever("\n Gestão de Colónias");
            opcao = consola.lerInteiro(opcoesMenu);

            switch (opcao) {
                case 1:
                    autenticarUtilizador();
                    break;
                case 2:
                    guardarESair();
                    break;
            }
        } while (opcao != opcoesMenu.length);
    }

    private void autenticarUtilizador() {
        //Pede email e password ao Sistema
        String email = consola.lerString("Email: ");
        String password = consola.lerString("Password: ");

        try {
            Autenticavel autenticado = sistema.autenticar(email, password);
            consola.escrever("\nSessão iniciada.");

            //escolhe o menu consoante o tipo de utilizador
            if (autenticado instanceof Administrador admin) {
                new MenuAdministrador(sistema, consola, admin).executar();
            } else if (autenticado instanceof Gestor gestor) {
                new MenuGestor(sistema, consola, gestor).executar();
            } else if (autenticado instanceof Habitante habitante) {
                new MenuHabitante(sistema, consola, habitante).executar();
            }
        } catch (SistemaException e) { //Se falhar, mostra a mensagem de erro
            consola.escrever("Falha na autenticação: " + e.getMessage());
        }
    }

    private void guardarESair() {
        try {
            sistema.guardar(FICHEIRO_DADOS);
            consola.escrever("Estado do sistema guardado em '' " + FICHEIRO_DADOS);
        } catch (IOException e) {
            consola.escrever("Erro ao guardar dados: " + e.getMessage());
        }
    }
}
