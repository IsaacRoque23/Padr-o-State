package state;
import contexto.Chamado;

public class EstadoAberto implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("Chamado em atendimento.");
        chamado.setEstado(new EstadoEmAtendimento());
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("Não é possivel aguardar cliente com chamado aberto");
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("Cliente ainda não foi solicitado");
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("Não é possível resolver um chamado que ainda está aberto ");
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("Chamado cancelado");
        chamado.setEstado(new EstadoCancelado());
    }
}