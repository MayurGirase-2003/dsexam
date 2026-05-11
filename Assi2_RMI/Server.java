import java.rmi.*;

public class Server {
    public static void main(String[] args) throws Exception {
        Calculator obj = new CalculatorImpl();
        Naming.rebind("rmi://localhost/Calc", obj);
        System.out.println("Server ready");
    }
}
