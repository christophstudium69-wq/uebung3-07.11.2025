package h1;

public class H1_main {
	public static void main(String[] args) {
		double  guthaben    = -100;
		double  monoEingang = 200;
		boolean negativ     = false;
		int     rating      = -2;
		boolean warnhinweis = false;
		
		if (guthaben < 0) {
			negativ = true;}
		else {
			negativ = false;}
		if (guthaben > 0)
			rating += 3;    // (rating + 3) = rating
		if (guthaben == 0)  
			rating += 2;    // (rating + 2) = rating
		if (guthaben < 0 & monoEingang > guthaben || guthaben < 0 & monoEingang==guthaben) 
		    rating += 1;    // (rating + 1) = rating
		if (guthaben < 0 & monoEingang < guthaben)
		    rating -= 1;    // (rating - 1) = rating
		if (guthaben < 0 & monoEingang < guthaben & rating < 0) {
		    warnhinweis = true;}
		else {warnhinweis = false;}
	
		// (==) Steht für: (Identisch)
		// (||) Steht für: (oder)

		System.out.println("guthaben = " + guthaben);
		System.out.println("monoEingang = " + monoEingang);
		System.out.println("negativ = " + negativ);
		System.out.println("rating = " + rating);
		System.out.println("warnhinweis = " + warnhinweis);
		   
	}
}
