import contexto.Chamado;

public class Main {

    public static void main(String[] args) {


        Chamado chamado1 = new Chamado("001", "Erro no sistema", "Isaac");

        chamado1.resolver();

        chamado1.iniciarAtendimento();

        chamado1.aguardarCliente();

        chamado1.resolver();

        chamado1.responderCliente();

        chamado1.resolver();

        chamado1.cancelar();

        System.out.println("\n=======================================================================");


        Chamado chamado2 = new Chamado("002", "Problema na internet", "Roque");

        chamado2.cancelar();

        chamado2.iniciarAtendimento();
    }
}