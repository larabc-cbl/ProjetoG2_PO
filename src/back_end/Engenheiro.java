package back_end;

/*
acrescenta a especialidade técnica
*/

public class Engenheiro extends Habitante {

    private String especialidadeTecnica;

    // Método construtor
    public Engenheiro(int id, String nome, String email, String password, String especialidadeTecnica) throws SistemaException {
        super(id, nome, email, password);
        setEspecialidadeTecnica(especialidadeTecnica);
    }

    // Métodos get e set
    
    //devolve a especialidade técnica
    public String getEspecialidadeTecnica() {
        return especialidadeTecnica;
    }

    //final pq é chamado pelo construtor
    //valida que não é nula nem vazia
    public final void setEspecialidadeTecnica(String especialidadeTecnica) throws SistemaException{
        if (especialidadeTecnica == null || especialidadeTecnica.isBlank()) {
            throw new SistemaException("A especialidade técnica é obrigatória.");
        }
        this.especialidadeTecnica = especialidadeTecnica;
    }

    
    //implementa o método abstrato de Habitante
    @Override
    public String getProfissao() {
        return "Engenheiro";
    }

    @Override
    public String toString() {
        return super.toString() + " Especialidade técnica: " + especialidadeTecnica;
    }
}
