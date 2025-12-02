public class CadastrarFilmes {
    public static void main(String[] args) {
        Filme filmnemo = new Filme();
        Filme filmmada = new Filme();
        Ator atornemo = new Ator();
        Ator atormada = new Ator();

//atribuir atribu filme nemo

        filmnemo.nome = "Procurando o nemo";
        filmnemo.valor = 10.00;
        filmnemo.lancamento = 2003;
        filmnemo.sinopse = "um peixe que se perde do seu pai";

//atribuir atribu ator nemo

        atornemo.nome = "Ed Murphi";
        atornemo.idade = 35;
        atornemo.id = 1254;

//atribuir atribu filme mada

        filmmada.nome = "Madagascar";
        filmmada.valor = 18.90;
        filmmada.lancamento = 2005;
        filmmada.sinopse = "Animais em busca de liberdade";
        filmmada.atorprincipal = atormada;


//atribuir atribu ator mada

        atormada.nome = "Robert dr";
        atormada.idade = 42;
        atormada.id = 5455;


        filmnemo.mostrarDetalhes();
        atornemo.mostrarDetalhes();

        atormada.mostrarDetalhes();
        filmmada.mostrarDetalhes();
    }
}


