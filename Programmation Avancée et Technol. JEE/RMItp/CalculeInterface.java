import java.rmi.Remote;
import java.rmi.RemoteException;

// public interface MessageInterface extends Remote {
//     String getMessage(int i, String msg) throws RemoteException;
// }

public interface CalculeInterface extends Remote {
    String getMessage(double n1, double n2, char oper) throws RemoteException;
}