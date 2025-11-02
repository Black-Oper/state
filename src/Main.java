public class Main {
    public static void main(String[] args) {
        System.out.println("=== Teste 1: Fluxo normal ===");
        Order pedido1 = new Order("#001");
        System.out.println("Status atual: " + pedido1.getStatus() + "\n");
        
        pedido1.pagar();
        System.out.println("Status atual: " + pedido1.getStatus() + "\n");
        
        pedido1.enviar();
        System.out.println("Status atual: " + pedido1.getStatus() + "\n");
        
        pedido1.entregar();
        System.out.println("Status atual: " + pedido1.getStatus() + "\n");

        System.out.println("\n=== Teste 2: Tentando ações inválidas ===");
        Order pedido2 = new Order("#002");
        
        pedido2.enviar(); // Tentando enviar sem pagar
        pedido2.entregar(); // Tentando entregar sem enviar
        System.out.println();

        System.out.println("\n=== Teste 3: Cancelamento ===");
        Order pedido3 = new Order("#003");
        pedido3.pagar();
        pedido3.cancelar();
        System.out.println("Status final: " + pedido3.getStatus());
        pedido3.enviar(); // Tentando enviar pedido cancelado
    }
}