package back_end;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
classe central do back_end
guarda tudo em HashMap(id, objeto)
gera os ids com contadores proprios por tipo de entidade
contem as regras e lança excecoes quando sao violadas
implementa Seriazable p/ gravar tudo o que o Sistema referencia
front_end nunca mexe nos mapas, apenas chama os metodos
*/

public class Sistema implements Serializable {

    //mapa com id(valor) e entidade(objeto)
    private final Map<Integer, Utilizador> utilizadores = new HashMap<>();
    private final Map<Integer, Colonia> colonias = new HashMap<>();
    private final Map<Integer, Missao> missoes = new HashMap<>();
    private final Map<Integer, Descoberta> descobertas = new HashMap<>();

    //contador por tipo de entidade
    private int proximoIdUtilizador = 1;
    private int proximoIdColonia = 1;
    private int proximoIdMissao = 1;
    private int proximoIdDescoberta = 1;

    //cria logo um admin p/ ser possivel entrar no sistema
    public Sistema() throws SistemaException {
        Administrador admin = new Administrador(proximoIdUtilizador, "Admin Principal", "admin@principal.pt", "admin123");
        utilizadores.put(admin.getId(), admin); //guarda no mapa
        proximoIdUtilizador++; //avança contador
    }

    //metodos
    
    //devolve o utilizador autenticado ou lanca excecao
    public Autenticavel autenticar(String email, String password) throws SistemaException {
        if (email != null && password != null) {
            for (Utilizador u : utilizadores.values()) {
                if (u instanceof Autenticavel aut
                        && aut.getEmail() != null
                        && aut.getEmail().equalsIgnoreCase(email)
                        && aut.autenticar(password)) {
                    return aut;
                }
            }
        }
        throw new SistemaException("Email ou password incorretos.");
    }

    //metodos para procurar por id
    public Habitante procurarHabitante(int id) throws NaoEncontradoException {
        Utilizador u = utilizadores.get(id);
        if (u instanceof Habitante h) { //instanceof distingue habitante de gestor/admin
            return h;
        }
        throw new NaoEncontradoException("habitante", id);
    }

    public Gestor procurarGestor(int id) throws NaoEncontradoException {
        Utilizador u = utilizadores.get(id);
        if (u instanceof Gestor g) {
            return g;
        }
        throw new NaoEncontradoException("gestor", id);
    }

    public Colonia procurarColonia(int id) throws NaoEncontradoException {
        Colonia c = colonias.get(id);
        if (c == null) {
            throw new NaoEncontradoException("colónia", id);
        }
        return c;
    }

    public Missao procurarMissao(int id) throws NaoEncontradoException {
        Missao m = missoes.get(id);
        if (m == null) {
            throw new NaoEncontradoException("missão", id);
        }
        return m;
    }

    //um gestor só pode mexer nas missoes que ele supervisiona
    public Missao procurarMissaoGestor(int id, Gestor gestor) throws NaoEncontradoException {
        Missao m = procurarMissao(id);
        if (!gestor.equals(m.getGestorResponsavel())) {
            throw new NaoEncontradoException("A missão com o id " + id + " não é supervisionada por este gestor.");
        }
        return m;
    }

    //metodos de registo utlizadores
    /*public void registarAdministrador(String nome, String email, String password) throws SistemaException {
        verificarEmailDuplicado(email);

        Administrador admin = new Administrador(proximoIdUtilizador, nome, email, password);
        utilizadores.put(admin.getId(), admin);
        proximoIdUtilizador++;
    }verificar*/

    public Gestor registarGestor(String nome, String email, String password, Colonia colonia) throws SistemaException {
        verificarEmailDuplicado(email);
        verificarColonia(colonia);
        Gestor gestor = new Gestor(proximoIdUtilizador, nome, email, password);
        utilizadores.put(gestor.getId(), gestor); 
        proximoIdUtilizador++;
        colonia.adicionarGestor(gestor);
        return gestor;
    }

    public Cientista registarCientista(String nome, String email, String password, String areaCientifica, Colonia colonia) throws SistemaException {
        verificarEmailDuplicado(email);
        verificarColonia(colonia);
        Cientista cientista = new Cientista(proximoIdUtilizador, nome, email, password, areaCientifica);
        utilizadores.put(cientista.getId(), cientista);
        proximoIdUtilizador++;
        colonia.adicionarHabitante(cientista);
        return cientista;
    }

    public Engenheiro registarEngenheiro(String nome, String email, String password, String especialidadeTecnica, Colonia colonia) throws SistemaException {
        verificarEmailDuplicado(email);
        verificarColonia(colonia);
        Engenheiro engenheiro = new Engenheiro(proximoIdUtilizador, nome, email, password, especialidadeTecnica);
        utilizadores.put(engenheiro.getId(), engenheiro);
        proximoIdUtilizador++;
        colonia.adicionarHabitante(engenheiro);
        return engenheiro;
    }

    public Explorador registarExplorador(String nome, String email, String password, Colonia colonia) throws SistemaException {
        verificarColonia(colonia);
        verificarEmailDuplicado(email);
        Explorador explorador = new Explorador(proximoIdUtilizador, nome, email, password);
        utilizadores.put(explorador.getId(), explorador); 
        proximoIdUtilizador++;
        colonia.adicionarHabitante(explorador);
        return explorador;
    }

    //Edita o nome e email, 
    public void atualizarHabitante(Habitante h, String nome, String email) throws SistemaException {
        verificarEmailDuplicado(email);
        h.setEmail(email);
        h.setNome(nome);
    }//verificar

    //nao se remove um habitante com descobertas ou com missões
    public void removerHabitante(Habitante h) throws SistemaException {
        if (!h.getDescobertas().isEmpty()) {
            throw new OperacaoNaoPermitidaException("O habitante tem descobertas registadas, logo não pode ser removido.");
        }

        if (!h.getMissoes().isEmpty()) {
            throw new OperacaoNaoPermitidaException("O habitante participa em missões, logo não pode ser removido.");
        }
        
        for (Colonia c : colonias.values()) {
            c.getListaHabitantes().remove(h);
        }
        utilizadores.remove(h.getId());
    }

    //nao se remove um gestor que supervisiona missoes
    public void removerGestor(Gestor g) throws SistemaException {
        if (g.getNumMissoesSupervisionadas() > 0) {
            throw new OperacaoNaoPermitidaException("O gestor supervisiona missões, logo não pode ser removido.");
        }

        for (Colonia c : colonias.values()) {
            c.getListaGestores().remove(g);
        }
        utilizadores.remove(g.getId());
    }
    
    //colonias
    public Colonia registarColonia(String nome, String planeta) throws SistemaException {
        //temos de ver se queremos criar um metod auxiliar do tipo verificarColoniaDuplicada
        //como fizemos no email ou deixamos esta verificacao que repete pelo menos 2 vezes em metodos diferentes
        for (Colonia c : colonias.values()) {
            if (c.getNomeColonia().equalsIgnoreCase(nome) && c.getPlaneta().equalsIgnoreCase(planeta)) {
                throw new DuplicadoException("Já existe uma colonia com este nome neste planeta");
            }
        }

        Colonia colonia = new Colonia(proximoIdColonia, nome, planeta);
        colonias.put(colonia.getIdColonia(), colonia);
        proximoIdColonia++;
        return colonia;
    }

    public void editarColonia(Colonia c, String nome, String planeta) throws SistemaException {
        for (Colonia outra : colonias.values()) {
            if (outra != c && outra.getNomeColonia().equalsIgnoreCase(nome) && outra.getPlaneta().equalsIgnoreCase(planeta)) {
                throw new DuplicadoException("Já existe uma colónia com este nome neste planeta.");
            }
        }
        c.setNomeColonia(nome);
        c.setPlaneta(planeta);
    }//verificar

    //só se remove colonia vazia
    public void removerColonia(Colonia c) throws SistemaException {
        if (!c.getListaHabitantes().isEmpty()) {
            throw new OperacaoNaoPermitidaException("A colónia tem habitantes, logo não pode ser removida.");
        }

        if (!c.getListaGestores().isEmpty()) {
            throw new OperacaoNaoPermitidaException("A colónia tem gestores, logo não pode ser removida.");
        }

        if (!c.getListaMissoes().isEmpty()) {
            throw new OperacaoNaoPermitidaException("A colónia tem missões, logo não pode ser removida.");
        }

        colonias.remove(c.getIdColonia());
    }

    //colonia de um gestor é aquela onde ele consta na lista de gestores
    public Colonia getColoniaGestor(Gestor g) throws SistemaException {
        for (Colonia c : colonias.values()) {
            if (c.getListaGestores().contains(g)) {
                return c;
            }
        }
        throw new SistemaException("O gestor não está associado a nenhuma colónia");
    }

    //missao
    public Missao registarMissao(String designacao, String objetivo, Gestor gestor) throws SistemaException {
        Colonia colonia = getColoniaGestor(gestor);
        for (Missao m : colonia.getListaMissoes()) {
            if (designacao != null && m.getDesignacao().equalsIgnoreCase(designacao)) {
                throw new DuplicadoException("Já existe uma missão com essa designação nesta colónia.");
            }
        }

        Missao missao = new Missao(proximoIdMissao, designacao, objetivo, gestor);
        missoes.put(missao.getIdMissao(), missao);
        proximoIdMissao++;
        colonia.adicionarMissao(missao);
        gestor.adicionarMissaoSupervisionada(missao);
        return missao;

    }

    public void adicionarParticipante(Missao m, Habitante h) throws SistemaException {
        if (m.getEstadoMissao() == Estado.CONCLUIDA) {
            throw new OperacaoNaoPermitidaException("A missão já está concluida, logo não podem ser adicionados participantes.");
        }

        Colonia colonia = getColoniaGestor(m.getGestorResponsavel());
        if (!colonia.getListaHabitantes().contains(h)) {
            throw new OperacaoNaoPermitidaException("O habitante não pertence à colónia da missão, logo não pode ser adicionado");
        }

        if (m.getEquipaParticipantes().contains(h)) {
            throw new OperacaoNaoPermitidaException("O habitante já faz parte da equipa");
        }

        m.getEquipaParticipantes().add(h);
        h.registarMissaoRealizada(m);
    }

    public void removerParticipante(Missao m, Habitante h) throws SistemaException {
        if (m.getEstadoMissao() == Estado.CONCLUIDA) {
            throw new OperacaoNaoPermitidaException("A missão já está concluída, logo não podem ser removidos participantes.");
        }
        if (!m.getEquipaParticipantes().contains(h)) {
            throw new OperacaoNaoPermitidaException("O habitante não faz parte da equipa.");
        }
        for (Descoberta d : descobertas.values()) {
            if (d.getMissaoAssociada().equals(m) && d.getHabResponsavel().equals(h)) {
                throw new OperacaoNaoPermitidaException("O habitante já registou descobertas nesta missão.");
            }
        }

        m.getEquipaParticipantes().remove(h);
        h.getMissoes().remove(m);
    }

    //passar de PLANEADA para EM_CURSO logo precisa de equipa
    public void iniciarMissao(Missao m) throws SistemaException {
        if (m.getEstadoMissao() != Estado.PLANEADA) {
            throw new OperacaoNaoPermitidaException("Só é possível iniciar missões planeadas.");
        }
        if (m.getEquipaParticipantes().isEmpty()) {
            throw new OperacaoNaoPermitidaException("A missão precisa de pelo menos um participante.");
        }
        m.setEstadoMissao(Estado.EM_CURSO);
    }

    //passar de EM_CURSO para CONCLUIDA
    public void concluirMissao(Missao m) throws SistemaException {
        if (m.getEstadoMissao() != Estado.EM_CURSO) {
            throw new OperacaoNaoPermitidaException("Só é possível concluir missões em curso.");
        }
        Colonia colonia = getColoniaGestor(m.getGestorResponsavel());   // valida antes de alterar

        m.setEstadoMissao(Estado.CONCLUIDA);
        colonia.setMissoesConcluidas(colonia.getMissoesConcluidas() + 1);
        for (Habitante h : m.getEquipaParticipantes()) {
            h.setMissoesRealizadas(h.getMissoesRealizadas() + 1);
        }
    } //verificar

    //descobertas
    public void registarDescoberta(Missao missao, Habitante responsavel, String tipo, String descricao, LocalDate data) throws SistemaException {
        if (data == null) {
            throw new SistemaException("A data da descoberta é obrigatória.");
        }
        if (missao.getEstadoMissao() == Estado.PLANEADA) {
            throw new OperacaoNaoPermitidaException("A missão ainda não foi iniciada.");
        }
        if (!missao.getEquipaParticipantes().contains(responsavel)) {
            throw new OperacaoNaoPermitidaException("O habitante não faz parte da equipa da missão.");
        }

        Descoberta descoberta = new Descoberta(proximoIdDescoberta, missao, responsavel, tipo, descricao, data);
        descobertas.put(descoberta.getIdDesc(), descoberta);
        proximoIdDescoberta++;
        responsavel.registarDescoberta(descoberta);
        responsavel.setDescobertasRegistadas(responsavel.getDescobertasRegistadas() + 1);
    }//verificar

    //verificar

    //getters das listas - verificar
    public List<Utilizador> getUtilizadores() {
        return new ArrayList<>(utilizadores.values());
    }

    public List<Colonia> getColonias() {
        return new ArrayList<>(colonias.values());
    }

    public List<Missao> getMissoes() {
        return new ArrayList<>(missoes.values());
    }

    public List<Descoberta> getDescobertas() {
        return new ArrayList<>(descobertas.values());
    }

    //metodos para os ficheiros - persistencia
    public void guardar(String ficheiro) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ficheiro))) {
            out.writeObject(this);
        }
    }

    public static Sistema carregar(String ficheiro) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(ficheiro))) {
            return (Sistema) in.readObject();
        }
    }   

    //metodos auxuliares privados
    private void verificarColonia(Colonia colonia) throws SistemaException {
        if (colonia == null || !colonias.containsKey(colonia.getIdColonia())) {
            throw new SistemaException("Tem de escolher uma colonia para o habitante");
        }
    }

    private void verificarEmailDuplicado(String email) throws DuplicadoException {
        for (Utilizador u : utilizadores.values()) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                throw new DuplicadoException("Já existe um utilizador registado com esse email.");
            }
        }
    }
}
