package h2;

public class H2_main {
	public static void main(String[] args) {
		int     jahr   = 2024;
		boolean schalt = false;
		
		if (jahr < 0) // Ist die Jahreszahl positiv/gültig?	
		System.out.println("Diese Jahreszahl ist nicht gültig!");
		else {
			if (jahr % 4 == 0) { // Ist die Jahreszahl ohne Rest durch 4 teilbar?
			schalt = true;
			System.out.println("schalt = " + schalt);}
		else {
			schalt = false;
		System.out.println("schalt = " + schalt);}
		// (%) Steht für: (geteilt-durch)
		
		}
	}
}
