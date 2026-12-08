package back_end;

import java.io.Serializable;
import java.util.Objects;

//O implements Serializable funciona como um "selo" que autoriza o Java a converter os teus objetos 
//(como o Sistema, as colónias, os habitantes e as missões) numa sequência de bytes para 
//serem gravados num ficheiro no disco rígido e recuperados mais tarde.
public abstract class Utilizador implements Serializable {
    
    private final int id; //é final pq o valor só pode ser atribuido 
    private String nome;
    private String email;
    private String password;

    public Utilizador(int id, String nome, String email, String password) {
        this.id = id;
        this.nome = nome; //ou setNome(nome) para ninguem criar utilizador sem nome
        this.email = email; //ou setEmail(email) para ninguem criar utilizador com email sem @
        setPassword(password); //ou this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
    

    public void setNome(String nome) {
        if(nome == null) {
            throw new IllegalArgumentException("O nome nao pode estar vazio");
        }
        this.nome = nome;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email inválido.");
        }
        this.email = email;
    }

    public void setPassword(String password) {
        if (password == null || password.length() < 4) {
            throw new IllegalArgumentException("Palavra passe inválida. Deve ter no minimo 4 caracteres");
        }
        this.password = password;
    }

    //verifica se a password inserida esta correta
    public boolean passwordCorreta(String tentativa) {
        return password.equals(tentativa);
    }
    
    // Outros métodos
    @Override
    public boolean equals(Object o) {
        if(this == o)
            return true;
        if(!(o instanceof Utilizador outro))
            return false;
        return id == outro.id || Objects.equals(email, outro.email);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id, email);
    }
    
    @Override
    public String toString() {
        return String.format("Id: %d | Nome: %s, Email: %s",
                id, nome, email);
    }

}
