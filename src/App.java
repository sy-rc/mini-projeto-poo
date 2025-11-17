public class App {
    public static void main(String[] args) {
        //Criando instâncias  
        //Os Filmes favoritos desssa Futura Developer
        Filme filme1 = new Filme("Os Últimos dias de Laura Palmer", 1993, "Terror/Crime", 135);
        Filme filme2 = new Filme ("Dirty Dancing: Ritmo Quente", 1987, "Romance/Dança",100);
        Filme filme3 = new Filme ("Forrest Gump: O Contador de Histórias", 1994, "Romance/Comédia", 132);
        Filme filme4 = new Filme ("O Quinto Elemento", 1997, "Ação/Ficção científica", 126);


        // As Series que não pode faltar 
        Serie serie1 = new Serie("Twin Peaks", 1990, "Drama/Mistério/Terror", 3, 18);
        Serie serie2 = new Serie("The Big Bang theory", 2007, "Sitcon", 12, 22);
        Serie serie3 = new Serie("Love, Death & Robots", 2019, "Terror/Ficção", 4, 10);
        Serie serie4 = new Serie("Monstro: A História de Ed Gein", 2025, "True crime", 1, 8);


        //Usando Polimorfismo
        Midia[] catalogo = {filme1, serie1,filme2, serie2,filme3, serie3,filme4, serie4};

        //Exibindo Poliorfismo 
        for (Midia midia : catalogo) {
            System.out.println(midia.exibirResumo());
        }
      
    }
}
