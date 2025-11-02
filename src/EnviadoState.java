class EnviadoState implements OrderState {
    @Override
    public void pagar(Order order) {
        System.out.println("Erro: O pedido já está pago.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("Erro: O pedido já foi enviado.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Pedido entregue com sucesso!");
        order.setState(new EntregueState());
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Erro: Não é possível cancelar um pedido já enviado.");
    }

    @Override
    public String getStatus() {
        return "Enviado";
    }
}