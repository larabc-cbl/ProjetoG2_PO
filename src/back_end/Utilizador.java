package back_end;

//O implements Serializable funciona como um "selo" que autoriza o Java a converter os teus objetos 
//(como o Sistema, as colónias, os habitantes e as missões) numa sequência de bytes para 
//serem gravados num ficheiro no disco rígido e recuperados mais tarde.

public abstract class  Utilizador implements Serializable{
    private final int id; //é final pq o valor só pode ser atribuido 
    private String nome;
    private String email;

    public Utilizador(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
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

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
    if(email == null || !email.contains("@"))
        throw new IllegalArgumentException("Email inválido.");
    this.email = email;
    }
    
    @Override
    public String toString() {
        return String.format("Id: % | Nome: %s, Email: %s",
                id, nome, email);
    }    
    
}
