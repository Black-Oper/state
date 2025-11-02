class NovoState implements OrderState {
    @Override
    public void pagar(Order order) {
        System.out.println("Pagamento confirmado! Pedido aguardando envio.");
        order.setState(new PagoState());
    }

    @Override
    public void enviar(Order order) {
        System.out.println("Erro: O pedido precisa ser pago antes de ser enviado.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Erro: O pedido precisa ser enviado antes de ser entregue.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Pedido cancelado com sucesso.");
        order.setState(new CanceladoState());
    }

    @Override
    public String getStatus() {
        return "Novo";
    }
}