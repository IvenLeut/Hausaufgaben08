package h1;

public class Bruch {
	public int zaehler;
	public int nenner;
	public Bruch (int zaehler, int nenner) {
		this.zaehler = zaehler;
		this.nenner = nenner;
	}
	private int ggT(int x, int y) {
		    x = Math.abs(x);
		    y = Math.abs(y);
		    if (x == 0) return y;
		    if (y== 0) return x;
		    while (y != 0) {
		        int rest = x % y;
		        x = y;
		        y = rest;
		    }
		    return x;	    
	}
	public void shorten() {
		 if (zaehler == 0) {
	            nenner = 1;
	            return;
	        }
		int r = ggT(zaehler, nenner);
		if (r!= 0) {
		zaehler = zaehler / r; 
		nenner = nenner / r;
		}
	}
	public boolean hasSameValueAs(Bruch b) {
		  if (b == null) {
	            return false;
	        }

	        Bruch c1 = new Bruch(this.zaehler, this.nenner);
	        Bruch c2 = new Bruch(b.zaehler, b.nenner);

	        c1.shorten();
	        c2.shorten();

	        return (c1.zaehler == c2.zaehler) && (c1.nenner == c2.nenner);
	}
}
