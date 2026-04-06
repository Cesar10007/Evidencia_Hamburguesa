package App;

public class App {

    public static void main(String[] args) {

        Hamburguesa hamburguesa1 = new Hamburguesa("Chasta", "Arabe", "Res", 1, true, false, "mediana", 18000);
        Hamburguesa hamburguesa2 = new Hamburguesa("Darla", "Ajonjoli", "Pollo", 2, true, true, "grande", 26000);

        System.out.println("=== SISTEMA DE PEDIDOS DE HAMBURGUESAS ===");
        hamburguesa1.mostrarInformacion();
        hamburguesa2.mostrarInformacion();
    }
}