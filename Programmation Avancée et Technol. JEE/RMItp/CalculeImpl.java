import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalculeImpl extends UnicastRemoteObject implements CalculeInterface {
    public CalculeImpl() throws RemoteException {
        super();
    }

    @Override
    public String getMessage(double n1, double n2, char oper) throws RemoteException {
        double result = 0;
        switch (oper) {
            case '+':
                result = n1 + n2;
                break;
            case '-':
                result = n1 - n2;
                break;
            case '*':
                result = n1 * n2;
                break;
            case '/':
                result = n1 / n2;
                break;
        }
        return String.valueOf(result);
    }
}
