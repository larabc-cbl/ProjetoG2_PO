package back_end;

public class Cientista extends Habitante {

    private String areaCientifica;

    // Método construtor
    public Cientista(int id, String nome, String email, String password, String areaCientifica) {
        super(id, nome, email, password);
        setAreaCientifica(areaCientifica);
    }

    // Métodos get e set
    public String getAreaCientifica() {
        return areaCientifica;
    }

    public void setAreaCientifica(String areaCientifica) {
        if (areaCientifica == null) {
            throw new IllegalArgumentException("A area cientifica e obrigatoria.");
        }
        this.areaCientifica = areaCientifica;
    }

    @Override
    public String getProfissao() {
        return "Cientista";
    }

    @Override
    public String toString() {
        return super.toString() + "Área Científica: " + areaCientifica;
    }
}
