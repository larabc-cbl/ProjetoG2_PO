package back_end;

/*
acrescenta a área científica
*/

public class Cientista extends Habitante {

    private String areaCientifica;

    // Método construtor
    public Cientista(int id, String nome, String email, String password, String areaCientifica) throws SistemaException {
        super(id, nome, email, password);
        setAreaCientifica(areaCientifica);
    }

    // Métodos get e set
    public String getAreaCientifica() {
        return areaCientifica;
    }

    //final porque é chamado pelo construtor
    //valida que não é nula nem vazia
    public final void setAreaCientifica(String areaCientifica) throws SistemaException {
        if (areaCientifica == null || areaCientifica.isBlank()) {
            throw new SistemaException("A área científica é obrigatória.");
        }
        this.areaCientifica = areaCientifica;
    }

    //implementa o método abstrato de Habitante
    @Override
    public String getProfissao() {
        return "Cientista";
    }

    @Override
    public String toString() {
        return super.toString() + " | Área Científica: " + areaCientifica;
    }
}
