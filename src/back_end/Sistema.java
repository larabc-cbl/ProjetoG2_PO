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

public class Sistema implements Serializable {

    //mapa com id e entidade
    private final Map<Integer, Utilizador> utilizadores = new HashMap<>();
    private final Map<Integer, Colonia> colonias = new HashMap<>();
    private final Map<Integer, Missao> missoes = new HashMap<>();
    private final Map<Integer, Descoberta> descobertas = new HashMap<>();

    //contador por tipo de entidade
    private int proximoIdUtilizador = 1;
    private int proximoIdColonia = 1;
    private int proximoIdMissao = 1;
    private int proximoIdDescoberta = 1;

    public Sistema() throws SistemaException {
        Administrador admin = new Administrador(proximoIdUtilizador, "Admin Principal", "admin@principal.pt", "admin123");
        utilizadores.put(admin.getId(), admin);
        proximoIdUtilizador++;
    }

    //metodos
    //gerar ids
    private int gerarIdUtilizador() {
        return proximoIdUtilizador++;
    }

    private int gerarIdColonia() {
        return proximoIdColonia++;
    }

    private int gerarIdMissao() {
        return proximoIdMissao++;
    }

    private int gerarIdDescoberta() {
        return proximoIdDescoberta++;
    }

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
        if (u instanceof Habitante h) {
            return h;
        }

        throw new NaoEncontradoException("Não existe nenhum habitante com o id " + id);
    }

    public Gestor procurarGestor(int id) throws NaoEncontradoException {
        Utilizador u = utilizadores.get(id);
        if (u instanceof Gestor g) {
            return g;
        }

        throw new NaoEncontradoException("Não existe nenhum gestor com o id " + id);
    }

    public Colonia procurarColonia(int id) throws NaoEncontradoException {
        Colonia c = colonias.get(id);
        if (c == null) {
            throw new NaoEncontradoException("Não existe colonia com o id " + id);
        }

        return c;
    }

    public Missao procurarMissao(int id) throws NaoEncontradoException {
        Missao m = missoes.get(id);
        if (m == null) {
            throw new NaoEncontradoException("Não existe missao habitante com o id " + id);
        }

        return m;
    }

    public Missao procurarMissaoGestor(int id, Gestor gestor) throws NaoEncontradoException {
        Missao m = procurarMissao(id);
        if (!gestor.equals(m.getGestorResponsavel())) {
            throw new NaoEncontradoException("A missão com o id " + id + " não é supervisionada por este gestor.");
        }

        return m;
    }

    //metodos de registo utlizadores
    public void registarAdministrador(String nome, String email, String password) throws SistemaException {
        verificarEmailDuplicado(email);

        Administrador admin = new Administrador(proximoIdUtilizador, nome, email, password);
        utilizadores.put(admin.getId(), admin);
        proximoIdUtilizador++;
    }

    public void registarGestor(String nome, String email, String password, Colonia colonia) throws SistemaException {
        verificarEmailDuplicado(email);
        verificarColonia(colonia);
        Gestor gestor = new Gestor(proximoIdUtilizador, nome, email, password);
        utilizadores.put(gestor.getId(), gestor);
        proximoIdUtilizador++;
        colonia.getListaGestores().add(gestor);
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

    public void atualizarHabitante(Habitante h, String nome, String email) throws SistemaException {
        verificarEmailDuplicado(email);
        h.setEmail(email);
        h.setNome(nome);
    }

    public void removerHabitante(Habitante h) throws SistemaException {

    }

    public void removerGestor(Gestor g) throws SistemaException {

    }

    /* public void registarHabitante(Habitante novoHabitante, Colonia colonia) throws SistemaException {
        if (novoHabitante == null) {
            throw new SistemaException("Habitante inválido.");
        }
        verificarEmailDuplicado(novoHabitante.getEmail());
        utilizadores.put(novoHabitante.getId(), novoHabitante);

        if (colonia != null && !colonia.getListaHabitantes().contains(novoHabitante)) {
            colonia.getListaHabitantes().add(novoHabitante);
        }
    }
     */
    public void registarColonia(String nome, String planeta) throws SistemaException {
        for (Colonia c : colonias.values()) {
            if (c.getNomeColonia().equalsIgnoreCase(nome) && c.getPlaneta().equalsIgnoreCase(planeta)) {
                throw new DuplicadoException("Já existe uma colonia com este nome neste planeta");
            }
        }

        Colonia colonia = new Colonia(proximoIdColonia, nome, planeta);
        colonias.put(colonia.getIdColonia(), colonia);
        proximoIdColonia++;
    }

    public void editarColonia(Colonia c, String nome, String planeta) throws SistemaException {

    }

    public void removerColonia(Colonia c) throws SistemaException {

    }

    public Colonia getColoniaGestor(Gestor g) throws SistemaException {
        for (Colonia c : colonias.values()) {
            if (c.getListaGestores().contains(g)) {
                return c;
            }
        }
        throw new SistemaException("O gestor não está associado a nenhuma colónia");
    }

    public Missao registarMissao(String designacao, String objetivo, Gestor gestor) throws SistemaException {
        Colonia colonia = getColoniaGestor(gestor);
        for (Missao m : colonia.getListaMissoes()) {
            if (m.getDesignacao().equalsIgnoreCase(designacao)) {
                throw new DuplicadoException("Já existe uma missão com essa designação nesta colónia.");
            }
        }

        Missao missao = new Missao(proximoIdMissao, designacao, objetivo, gestor);
        missoes.put(missao.getIdMissao(), missao);
        proximoIdMissao++;
        colonia.getListaMissoes().add(missao);
        gestor.adicionarMissaoSupervisionada(missao);
        return missao;

    }

    public void adicionarParticipante(Missao m, Habitante h) throws SistemaException {

    }

    public void removerParticipante(Missao m, Habitante h) throws SistemaException {

    }

    public void iniciarMissao(Missao m) throws SistemaException {

    }

    public void concluirMissao(Missao m) throws SistemaException {

    }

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
        descobertas.put(descoberta.getIdDescoberta(), descoberta);
        proximoIdDescoberta++;
        responsavel.registarDescoberta(descoberta);
        responsavel.setDescobertasRegistadas(responsavel.getDescobertasRegistadas() + 1);
    }

    //metodos auxuliares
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

    //getters das listas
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

    
    //metodos para os ficheiros
    public void guardar(String FICHEIRO_DADOS) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FICHEIRO_DADOS))) {
            out.writeObject(this);
        }
    }

    public static Sistema carregar(String FICHEIRO_DADOS) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FICHEIRO_DADOS))) {
            return (Sistema) in.readObject();
        }
    }
}
