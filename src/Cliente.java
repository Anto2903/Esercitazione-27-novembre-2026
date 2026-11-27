
public class Cliente {
	public int id;
	public boolean nuovoCliente;
	public double totaleAcquisti;
	
	public void schedaCliente() {
		System.out.println("SCHEDA CLIENTE VESTINJAVA");
		System.out.println("");
		System.out.println("ID cliente " + id);
		System.out.println("");
		
		if (nuovoCliente) {
			System.out.println("Stato: Nuovo cliente");
			System.out.println("");
		} else {
			System.out.println("Stato: Vecchio cliente");
			System.out.println("");
		} //fine else
		System.out.println("Totale acquisti: " + totaleAcquisti);
	} //fine if
	
} //fine void
