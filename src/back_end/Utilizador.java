package back_end;

import java.io.Serializable;
import java.util.Objects;

//O implements Serializable funciona como um "selo" que autoriza o Java a converter os teus objetos 
//(como o Sistema, as colónias, os habitantes e as missões) numa sequência de bytes para 
//serem gravados num ficheiro no disco rígido e recuperados mais tarde.
public abstract class Utilizador implements Autenticavel, Serializable {

    private final int id; //é final pq o valor só pode ser atribuido 
    private String nome;
    private String email;
    private String password;

    // Método construtor
    public Utilizador(int id, String nome, String email, String password) throws SistemaException {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.password = password;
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

    public void setNome(String nome) throws SistemaException {
        if (nome == null) {
            throw new SistemaException("O Nome e obrigatorio!\n");
        }
        this.nome = nome;
    }

    public void setEmail(String email) throws SistemaException {
        if (email == null || !email.contains("@")) {
            throw new SistemaException("Email invalido!\n");
        }
        this.email = email;
    }

    public void setPassword(String password) throws SistemaException {
        if (password == null || password.length() < 4) {
            throw new SistemaException("Palavra passe invalida! Deve ter no minimo 4 caracteres.\n");
        }
        this.password = password;
    }

    // Outros métodos
    
    //verifica se a password inserida esta correta
    @Override
    public boolean autenticar(String password) {
        return this.password.equals(password);
    }
    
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
