import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServerRmi {
    public static void main(String[] args) {
        try {
            CalculeImpl calculeService = new CalculeImpl();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("CalculeService", calculeService);

            System.out.println("RMI server started on port 1099");
            System.out.println("Registered service: CalculeService");
        } catch (Exception exception) {
            System.err.println("RMI server error: " + exception.getMessage());
            exception.printStackTrace();
        }
    }
}
