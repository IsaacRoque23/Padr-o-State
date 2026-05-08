package state;

import contexto.Chamado;


public class EstadoEmAtendimento implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("Chamado já está em atendimento");
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("Chamado aguardando cliente");
        chamado.setEstado(new EstadoAguardandoCliente());
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("Chamado já está em atendimento");
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("Chamado resolvido");
        chamado.setEstado(new EstadoResolvido());
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("Chamado cancelado");
        chamado.setEstado(new EstadoCancelado());
    }
}