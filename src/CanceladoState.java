class CanceladoState implements OrderState {
    @Override
    public void pagar(Order order) {
        System.out.println("Erro: O pedido foi cancelado.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("Erro: O pedido foi cancelado.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Erro: O pedido foi cancelado.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("O pedido já está cancelado.");
    }

    @Override
    public String getStatus() {
        return "Cancelado";
    }
}