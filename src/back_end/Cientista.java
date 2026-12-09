package back_end;
import back_end.SistemaException;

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

    public void setAreaCientifica(String areaCientifica) throws SistemaException {
        if (areaCientifica == null) {
            throw new SistemaException("A area cientifica e obrigatoria.");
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
