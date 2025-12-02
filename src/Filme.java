public class Filme {

    String nome;
    int lancamento;
    String sinopse;
    double valor;
    Ator atorprincipal;
    Ator ator = new Ator();





    void mostrarDetalhes(){
        System.out.println("--------Mostrando detalhes do filme--------");
        if(nome != null){
            System.out.println(nome);
        }else{
            System.out.println("Valor faltante");
        }
        if(sinopse != null){
            System.out.println(sinopse);
        }else{
            System.out.println("Valor faltante");
        }
        if(lancamento != 0){
            System.out.println(lancamento);
        }else{
            System.out.println("Valor faltante");
        }
        if(valor != 0){
            System.out.println(valor);
        }else{
            System.out.println("Valor faltante");
        }
        if(atorprincipal != null){
            System.out.println(atorprincipal);
        }else{
            System.out.println("Valor faltante");
        }






    }
}
