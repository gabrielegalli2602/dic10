package dic10_esercizio;
import java.util.Scanner;

public class Cellulare {

	private double creditoDisponibile;
	private int chiamateEffettuate, tariffa;
	private Scanner tastierino;
	
	public Cellulare(Scanner input) {
		tastierino = input;
	}
	
	public void menu() {
		
		System.out.println("Benvenuto nel menù di selezione del tuo cellulare. Utilizza il tastierino numerico, per poter navigare nel menù e scegliere un'operazione da compiere, digitando il numero corrispondente all'azione desiderata:");
		System.out.println();
		
		System.out.println("1) Ricarica");
		System.out.println("2) Imposta tariffa");
		System.out.println("3) Chiama");
		System.out.println("4) Credito");
		System.out.println("5) Contatore chiamate");
		System.out.println("6) Azzera chiamate");
		System.out.println("7) Spegni");
		
	}
	
	public void ricarica() {
		
		if(creditoDisponibile>5) {
			System.out.println("Sembrerebbe che ti sia rimasto del credito residuo di "+creditoDisponibile+" €. Continuare ugualmente con l'operazione? [Y | N]: ");
			String scelta;
			
			do {
				
				scelta = tastierino.next();
				
				switch(scelta) {
				
				case "Y":					
					break;
					
				case "N":
					return;
					
				default:
					System.out.println("Decisione incorretta. Reinserire la risposta rispettando Y = Yes oppure N = No");
					break;
				
				}
				
			}	while (!scelta.equals("Y") && !scelta.equals("N"));
			
		}		
		
		int importo;		
		do {
					
			System.out.println("Importo da ricaricare? [5 | 10 | 25]: ");
			importo = tastierino.nextInt();
					
			switch(importo) {
					
			case 5, 10, 25:
				creditoDisponibile += importo;
				System.out.println("Ricarica avvenuta con successo. Credito: "+creditoDisponibile+" €");
				break;
			default:
				System.out.println("Importo inserito non valido. Inserire l'importo corretto");
				break;
					
			}
					
		}	while (importo!=5 && importo!=10 && importo!=25);
				
	}
	
	public void impostaTariffa() {
		
		if (tariffa>0) {
			
			System.out.println("Sembrerebbe che tu abbia già impostato una tariffa. Al momento paghi "+tariffa+" centesimi al minuto. Vorresti cambiare il tuo piano tariffario? [Y | N]: ");
			String scelta;
			
			do {
				
				scelta = tastierino.next();
				
				switch(scelta) {
				
				case "Y":					
					break;
					
				case "N":
					return;
					
				default:
					System.out.println("Decisione incorretta. Reinserire la risposta rispettando Y = Yes oppure N = No");
					break;
				
				}
				
			}	while (!scelta.equals("Y") && !scelta.equals("N"));
			
		}
		
		System.out.println("Tariffa da impostare? [centesimi al minuto]: ");
		tariffa = tastierino.nextInt();
		
		while(tariffa<=0){
			
			System.out.println("Tariffa inserita non valido. Ritentare: ");
			tariffa = tastierino.nextInt();
			
		}
		
		System.out.println("Tariffa impostata con successo. Tariffa: "+tariffa+" centesimi/minuto");
		
	}
	
	public void chiama() {
		
		if (creditoDisponibile>0 && tariffa>0) {
			System.out.println("Chi stai cercando di contattare? Inserire numero di telefono: ");
			String telefono = tastierino.next();
			
			while(telefono.length()!=10) {
				
				System.out.println("Numero di telefono inserito inesistente. Ritentare: ");	
				telefono = tastierino.next();				
				
			}
			
			System.out.println("Per quanti minuti intendete chiacchierare con il destinatario? : ");
			int minuti = tastierino.nextInt();
			
			while(minuti<=0){
				
				System.out.println("Numero di minuti inserito non valido. Ritentare: ");
				minuti = tastierino.nextInt();
				
			}
			
			creditoDisponibile = creditoDisponibile - (tariffa*minuti/100.0);
			
			if (creditoDisponibile < 0) {
				
				System.out.println("Spiacenti, ma in base al credito disponibile e alla tariffa applicata, questa chiamata verso "+telefono+" è stata interrotta per credito insufficiente. Si consiglia di effettuare una ricarica al più presto.");
				creditoDisponibile = 0;
				
			}	else {
				
					System.out.println("Tentativo di chiamata riuscito.");
				
				}
			chiamateEffettuate++;
		}	else {
			
				System.out.println("Ci dispiace, ma non è possibile effettuare chiamate poichè il credito e/o la tariffa non sono stati dichiarati. Si consiglia di effettuare le due operazioni al più presto.");
			
			}
		
		
	}
	
	public void credito() {
		System.out.println("Il tuo credito disponibile ammonta a: "+creditoDisponibile+"€");
	}
	
	public void contatoreChiamate() {
		System.out.println("Hai effettuato in totale: "+chiamateEffettuate+" chiamate.");
	}
	
	public void azzeraChiamate() {
		chiamateEffettuate = 0;
		System.out.println("Chiamate azzerate");
	}
	
	public void spegni() {
		System.out.println("Cellulare spento");
	}
	
}
