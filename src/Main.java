public class Main {

    public static void main(String[] args) {
    try {
        Cliente cliente1 = new Cliente("polyana", "pollyf09@gmail.com", "991209", "987562");
        Cliente cliente2 = new Cliente("mari", "mari123@gmail.com", "0", "984612225");
    } catch (Exception e) {
        IO.println(" Deu erro!"+ e.getMessage());
    }


 }
}
