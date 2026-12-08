package back_end;

public class Engenheiro extends Habitante {

    private String especialidadeTecnica;

    // Método construtor
    public Engenheiro(int id, String nome, String email, String password, String especialidadeTecnica) {
        super(id, nome, email, password);
        setEspecialidadeTecnica(especialidadeTecnica);
    }

    // Métodos get e set
    public String getEspecialidadeTecnica() {
        return especialidadeTecnica;
    }

    public void setEspecialidadeTecnica(String especialidadeTecnica) {
        if (especialidadeTecnica == null) {
            throw new IllegalArgumentException("A especialidade tecnica e obrigatoria.");
        }
        this.especialidadeTecnica = especialidadeTecnica;
    }

    @Override
    public String getProfissao() {
        return "Engenheiro";
    }

    @Override
    public String toString() {
        return super.toString() + " Especialidade tecnica: " + especialidadeTecnica;
    }
}
