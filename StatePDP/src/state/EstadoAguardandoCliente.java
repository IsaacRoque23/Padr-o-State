package state;

import contexto.Chamado;

public class EstadoAguardandoCliente implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("Aguardando resposta do cliente");
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("Chamado já está aguardando cliente");
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("Cliente respondeu, Voltando para atendimento");
        chamado.setEstado(new EstadoEmAtendimento());
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("Não é possível resolver enquanto aguarda cliente");
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("Chamado cancelado");
        chamado.setEstado(new EstadoCancelado());
    }
}