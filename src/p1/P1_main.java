package p1;

public class P1_main {
	public static void main(String[] args) {
		Bruch f;
		f = new Bruch (22, 10);
		Bruch ff = new Bruch (11, 5);
		f.shorten();
		System.out.println(f.zaehler + "/" + f.nenner);
System.out.println( f.hasSameValue(ff));
	
	}

}
