
public class ClienteTest {

	public static void main(String[] args) {
		Cliente mioCliente = new Cliente();

		mioCliente.id = 5874;
		mioCliente.nuovoCliente = false;
		mioCliente.totaleAcquisti = 135.50;
		
		mioCliente.schedaCliente();
	}

}
