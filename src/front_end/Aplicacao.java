package front_end;

import back_end.Habitante;
import back_end.Gestor;
import back_end.Administrador;
import back_end.Autenticavel;
import back_end.Sistema;
import back_end.SistemaException;

public class Aplicacao {

    //private static final String FICHEIRO_DADOS = "sistema_colonias.dat"; tudo relacionado com ficheiros esta em con«mentario pq falta criar metodos em sistema
    private Sistema sistema;
    private final Consola consola;

    public Aplicacao() {
        this.consola = new Consola();
        this.sistema = carregarSistemaInicial();
    }

    public static void main(String[] args) {
        new Aplicacao().iniciar();
    }

    private Sistema carregarSistemaInicial() {
        /*try { 
            return Sistema.carregar(FICHEIRO_DADOS);
        } catch (IOException | ClassNotFoundException e) {
            consola.escrever("Sem dados anteriores guardados. A iniciar novo sistema.");
            try {
                return new Sistema();
            } catch (SistemaException ex) {
                consola.escreverErro("Erro crítico ao inicializar o sistema: " + ex.getMessage());
                throw new IllegalStateException(ex);
            }
        }*/ return null;//apagar isto depois
    }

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
        String email = consola.lerString("Email: ");
        String password = consola.lerString("Password: ");

        try {
            Autenticavel autenticado = sistema.autenticar(email, password);
            consola.escrever("\nSessão iniciada.");

            if (autenticado instanceof Administrador admin) {
                new MenuAdministrador(sistema, consola, admin).executar();
            } else if (autenticado instanceof Gestor gestor) {
                new MenuGestor(sistema, consola, gestor).executar();
            } else if (autenticado instanceof Habitante habitante) {
                new MenuHabitante(sistema, consola, habitante).executar();
            }
        } catch (SistemaException e) {
            consola.escrever("Falha na autenticação: " + e.getMessage());
        }
    }

    private void guardarESair() {
        /*    try{
            sistema.guardar(FICHEIRO_DADOS);
            consola.escrever("Estado do sistema guardado em '' " + FICHEIRO_DADOS);
        }catch(IOException e){
            consola.escrever("Erro ao guardar dados: " + e.getMessage());
        }*/
    }

}
