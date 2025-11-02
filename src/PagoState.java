class PagoState implements OrderState {
    @Override
    public void pagar(Order order) {
        System.out.println("Erro: O pedido já está pago.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("Pedido enviado! Aguardando entrega.");
        order.setState(new EnviadoState());
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Erro: O pedido precisa ser enviado primeiro.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Pedido cancelado. Reembolso será processado.");
        order.setState(new CanceladoState());
    }

    @Override
    public String getStatus() {
        return "Pago";
    }
}