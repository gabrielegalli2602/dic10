package dic10_esercizio;
import java.util.Scanner;

public class CellulareTest {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		Cellulare mioCellulare = new Cellulare(input);
		int opzione;
		
		do {
			
			mioCellulare.menu();
			System.out.println();
			System.out.println("Operazione da effettuare: ");
			opzione = input.nextInt();
			
			switch(opzione) {
			
			case 1:
				mioCellulare.ricarica();
				break;
			case 2:
				mioCellulare.impostaTariffa();
				break;
			case 3:
				mioCellulare.chiama();
				break;
			case 4:
				mioCellulare.credito();
				break;
			case 5:
				mioCellulare.contatoreChiamate();
				break;
			case 6:
				mioCellulare.azzeraChiamate();
				break;
			case 7:
				input.close();
				mioCellulare.spegni();
				break;
			default:
				System.out.println("Operazione digitata inesistente. Per favore inserire un'opzione valida");
				break;
			
			}
			
		}	while (opzione != 7);
		
		System.exit(0);

	}

}
