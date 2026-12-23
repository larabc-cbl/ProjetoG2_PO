package back_end;

import java.io.Serializable;
import java.util.Objects;

/*
classe abstrata de todos os utilizadores(admin, gestor, habitante)
guarda o que lhes é comum (herança)
abstrata porque nuca se cria um utilizador genérico
é a herança
implementa Seriazable para poder ser gravada em ficheiros
*/

public abstract class Utilizador implements Autenticavel, Serializable {

    private final int id;  //final pq nunca muda depois de criado
    private String nome;
    private String email;
    private String password;

    // Método construtor
    public Utilizador(int id, String nome, String email, String password) throws SistemaException {
        this.id = id;
        setNome(nome);  //usa setters para reaproveitar as validações
        setEmail(email);
        setPassword(password);
    }

    // Métodos get e set
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String getEmail() {
        return email;
    }

    //são final pq são chamados pelo contrutor, por isso nenhum descendente os pode alterar
    //valida que o nome não é nulo nem vazio antes de o guardar
    public final void setNome(String nome) throws SistemaException {
        if (nome == null || nome.isBlank()) {
            throw new SistemaException("O nome é obrigatório!\n");
        }
        this.nome = nome;
    }

    //valida que o email não é nulo e tem @
    public final void setEmail(String email) throws SistemaException {
        if (email == null || !email.contains("@")) {
            throw new SistemaException("Email inválido!\n");
        }
        this.email = email;
    }

    //valida que a password não é nula e tem pelo menos 4 caracteres.
    public final void setPassword(String password) throws SistemaException {
        if (password == null || password.length() < 4) {
            throw new SistemaException("Palavra passe inválida! Deve ter no minimo 4 caracteres.\n");
        }
        this.password = password;
    }
    
    
    // Outros métodos
    
    //verifica se a password inserida está correta
    //Método exigido pela interface Autenticavel. Devolve true se a password recebida for igual à guardada.
    @Override
    public boolean autenticar(String password) {
        return this.password.equals(password);
    }
    
    //Se dois objetos são iguais segundo o equals, têm de ter o mesmo hasCode. se isso falhar, um HashMap pode não encontrar o objeto mesmo que ele exista 
    //dois utilizadores são iguais se tiverem o mesmo id
    //usa o id (imutável), paetilhada por Admin, Gestor e Habitante
    @Override
    public boolean equals(Object o) {
        if (this == o) 
            return true;
        if (!(o instanceof Utilizador outro))
            return false;
        return id == outro.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return String.format("Id: %d | Nome: %s, Email: %s",
                id, nome, email);
    }

}
