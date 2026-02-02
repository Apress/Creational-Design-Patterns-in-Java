package singleton.demo4;

public enum Captain {
	INSTANCE;  
	private Captain() {
		System.out.println("A new captain is elected.");
	}
    public static Captain getCaptainInstance() {
    	System.out.println("The existing captain will go for the coin toss.");
		return INSTANCE;
    }
}
