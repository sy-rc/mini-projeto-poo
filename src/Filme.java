public class Filme extends Midia {

    private int duracaoMinutos;
    public Filme() {}

    // Construtor sobrecarragado 

    public Filme(String titulo, int anoLancamento, String genero, int duracaoMinutos) {
        super(titulo, anoLancamento, genero);
        setDuracaoMinutos(duracaoMinutos);
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    } 

    public void setDuracaoMinutos(int duracaoMinutos) {
        if (duracaoMinutos <= 0) {
            throw new IllegalArgumentException("Duração deve ser maior que zero.");
        } 
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    
    public String exibirResumo() {
        return super.exibirResumo() + String.format(
            "| Duração: %d min", duracaoMinutos
        );
    }
    
}
