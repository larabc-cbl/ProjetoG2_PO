package back_end;

/*
estados possíveis de uma missão
ao usarmos enum garantimos que só existem os estados declarados
Enum: lista fechada de valores
*/
public enum Estado {
    PLANEADA("Planeada"),
    EM_CURSO("Em curso"),
    CONCLUIDA("Concluida");

    private final String descricao;

    Estado(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
