package p1;

public class Bruch {
	
	
	int zaehler;
	int nenner;
	
	
	public Bruch(int zaehler, int nenner ) {
		this.zaehler = zaehler;
		this.nenner = nenner;
	}
	

	private int ggT (int x, int y) {
		// sei x grösser als y
		while (y != 0) {

		int rest = x % y;

		x = y;
		y = rest;
	
		
		
	}return x;
	}
		public void shorten () {
			int teiler = ggT (zaehler, nenner);
	zaehler = zaehler / teiler;
	nenner = nenner / teiler;

		}
		
		public boolean hasSameValue ( Bruch b) {
			if ( this.zaehler * b.nenner == b.zaehler * this.nenner) {
				return true;
			} else {
				return false;
			}
		}
		
		
		
	

}
