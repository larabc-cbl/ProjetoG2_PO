package back_end;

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
        int idAdmin = gerarIdUtilizador();
        Administrador admin = new Administrador(idAdmin, "Admin Principal", "admin@principal.pt", "admin123");
        this.utilizadores.put(idAdmin, admin);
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

    //metodos de registo 
    public void registarAdministrador(String nome, String email, String password) throws SistemaException {
        verificarEmailDuplicado(email);
        int id = gerarIdUtilizador();
        utilizadores.put(id, new Administrador(id, nome, email, password));
    }

    public void registarGestor(String nome, String email, String password, Colonia colonia) throws SistemaException {
        verificarEmailDuplicado(email);
        int id = gerarIdUtilizador();
        Gestor novoGestor = new Gestor(id, nome, email, password);
        utilizadores.put(id, novoGestor);

        if (colonia != null && !colonia.getListaGestores().contains(novoGestor)) {
            colonia.getListaGestores().add(novoGestor);
        }
    }

    public void registarHabitante(Habitante novoHabitante, Colonia colonia) throws SistemaException {
        if (novoHabitante == null) {
            throw new SistemaException("Habitante inválido.");
        }
        verificarEmailDuplicado(novoHabitante.getEmail());
        utilizadores.put(novoHabitante.getId(), novoHabitante);

        if (colonia != null && !colonia.getListaHabitantes().contains(novoHabitante)) {
            colonia.getListaHabitantes().add(novoHabitante);
        }
    }
    
    public void registarColonia(String nome, String planeta) throws DuplicadoException {
        for (Colonia c : colonias.values()) {
            if (c.getNomeColonia().equalsIgnoreCase(nome) && c.getPlaneta().equalsIgnoreCase(planeta)) {
                throw new DuplicadoException("Já existe uma colonia com este nome neste planeta");
            }
        }
        int id = gerarIdColonia();
        colonias.put(id, new Colonia(id, nome, planeta));
    } 
    
    public Cientista registarCientista(String nome, String email, String password, String areaCientifica, Colonia colonia) throws SistemaException{
        verificarEmailDuplicado(email);
        Cientista c = new Cientista(gerarIdUtilizador(), nome, email, password, areaCientifica);
        guardarHabitante(c, colonia);
        return c;
    }
    
    public Engenheiro registarEngenheiro(String nome, String email, String password, String especialidadeTecnica, Colonia colonia) throws SistemaException{
        verificarColonia(colonia);
        verificarEmailDuplicado(email);
        Engenheiro e = new Engenheiro(gerarIdUtilizador(), nome, email, password, especialidadeTecnica);
        guardarHabitante(e, colonia);
        return e;
    }

    public Explorador registarExplorador(String nome, String email, String password, Colonia colonia) throws SistemaException{
        verificarColonia(colonia);
        verificarEmailDuplicado(email);
        Explorador e = new Explorador(gerarIdUtilizador(), nome, email, password);
        guardarHabitante(e, colonia);
        return e;
    }
    
    private void verificarColonia(Colonia colonia) throws SistemaException{
        if(colonia == null)
            throw new SistemaException("Tem de escolher uma colonia para o habitante");  
    }
    
    private void verificarEmailDuplicado(String email) throws DuplicadoException {
        for (Utilizador u : utilizadores.values()) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                throw new DuplicadoException("Já existe um utilizador registado com esse email.");
            }
        }
    }

    public void registarMissao(String designacao, String objetivo, Gestor gestorResp) throws DuplicadoException {
        for (Missao m : missoes.values()) {
            if (m.getDesignacao().equalsIgnoreCase(designacao)) {
                throw new DuplicadoException("Já existe uma colonia com essa designação");
            }
        }
        int id = gerarIdMissao();
        Missao novaMissao = new Missao(id, designacao, objetivo, gestorResp);
        missoes.put(id, novaMissao);

        //Associa também a missão à lista do gestor responsável
        //if (gestorResp!= null) 
        //  gestorResp.adicionarMissao(novaMissao);
    }

    public void registarDescoberta(Missao missao, Habitante responsavel, String tipo, String descricao, LocalDate data) throws DuplicadoException {
        int id = gerarIdDescoberta();
        Descoberta novaDescoberta = new Descoberta(id, missao, responsavel, tipo, descricao, data);
        descobertas.put(id, novaDescoberta);

        //Associa também a descoberta ao histórico do habitante
        //if(responsavel != null)
        // responsavel.getDescobertasRegistadas().add(novaDescoberta);
    }
    

    
    public void guardarHabitante(Habitante h, Colonia colonia){
        utilizadores.put(h.getId(), h);
        colonia.adicionarHabitante(h);
    }
    
    
    
    
    
    public Habitante procurarHabitante(int id) throws NaoEncontradoException{
        Utilizador u = utilizadores.get(id);
        if(u instanceof Habitante h)
            return h;
        
        throw new NaoEncontradoException("Não existe nenhum habitante com o id " + id);
    }
    
    public Gestor procurarGestor(int id) throws NaoEncontradoException{
        Utilizador u = utilizadores.get(id);
        if(u instanceof Gestor g)
            return g;
        
        throw new NaoEncontradoException("Não existe nenhum gestor com o id " + id);
    }
    
    public Colonia procurarColonia(int id) throws NaoEncontradoException{
        Colonia c = colonias.get(id);
        if(c == null)
            throw new NaoEncontradoException("Não existe colonia habitante com o id " + id);
        
        return c;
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
}
