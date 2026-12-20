package back_end;

/*
estados possiveis de uma missao
ao usarmos unum garantimos ue so existem os estados declarados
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
