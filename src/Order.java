class Order {
    private OrderState state;
    private final String id;

    public Order(String id) {
        this.id = id;
        this.state = new NovoState(); // Estado inicial
        System.out.println("Pedido " + id + " criado com status: " + state.getStatus());
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void pagar() {
        state.pagar(this);
    }

    public void enviar() {
        state.enviar(this);
    }

    public void entregar() {
        state.entregar(this);
    }

    public void cancelar() {
        state.cancelar(this);
    }

    public String getStatus() {
        return state.getStatus();
    }

    public String getId() {
        return id;
    }
}