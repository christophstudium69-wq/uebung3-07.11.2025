package h3;

public class H3_main {
	public static void main(String [] args) {
		int max = 5; 
		int fix = 2; 
		int wartend = 2;
		boolean istVoll = true;
		
		 System.out.println("Vor Vergabe:");
	     System.out.println("Maximal mögliche Fixplätze: " + max);
	     System.out.println("Bereits vergebene Fixplätze: " + fix);
	     System.out.println("Warteliste: " + wartend + " Personen");
	     System.out.println();
		
		while (max > fix && wartend > 0) {
			fix++;
			wartend--;}
		
		if (max == fix) {
		istVoll = true;
		} else {
		istVoll = false;}
		
		System.out.println("Nach Vergabe:");
        System.out.println("Vergebene Fixplätze: " + fix);
        System.out.println("Verbleibende Warteliste: " + wartend);
        System.out.println("Ist Veranstaltung voll? " + istVoll);
	}

}
