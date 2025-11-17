public class Midia {
    private String titulo;
    private int anoLancamento;
    private String genero;

    //Cronstutor padrão
    public Midia() {} 

    //Contrutor  sobrecarregado
    public Midia(String titulo, int anoLancamento, String genero) {
        setTitulo(titulo);
        setAnoLancamento(anoLancamento);
        setGenero(genero);

    } 

    // Getters e Setters com validação
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser vazio.");
        }
        this.titulo = titulo;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        if (anoLancamento < 1888) { // Ano do primeiro filme
            throw new IllegalArgumentException("Ano de lançamento inválido.");
        }
        this.anoLancamento = anoLancamento;
    }

    public String getGenero() {
         return genero;
    }
    
    public void setGenero(String genero) {
        if (genero == null || genero.trim().isEmpty()) {
            throw new IllegalArgumentException("Gnênero não pode ser vazio.");
        }
        this.genero = genero;
    }

    // Método polimórfico
    
    public String exibirResumo() {
        return String.format(
            "Título: %s | Ano: %d | Gênero: %s",
            titulo, anoLancamento, genero
        );
    }


}
