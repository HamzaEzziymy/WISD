import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientRmi {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            //message
            // MessageInterface service =
            //         (MessageInterface) registry.lookup("MessageService");

            // String result = service.getMessage(5, "Hello RMI");
            // System.out.println(result);

            //calcule
            CalculeInterface service = (CalculeInterface) registry.lookup("CalculeService");
            String result = service.getMessage(32, 23, '-');
            System.out.println(result);

    
         
        } catch (Exception exception){
            exception.printStackTrace();
        }
    }
}




