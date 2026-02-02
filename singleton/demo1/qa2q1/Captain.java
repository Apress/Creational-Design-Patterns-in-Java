package singleton.demo1.qa2q1;

public final class Captain {

	private static Captain CAP_INSTANCE;

	// The private constructor prevents the use of "new" outside of this class itself
	private Captain() {
		System.out.println("A new captain is elected.");
	}

//	public static synchronized Captain getCaptainInstance() {    // Used in Demo1
	public static Captain getCaptainInstance() { // Used in Q2.1 
		// Lazy initialization
		if (CAP_INSTANCE == null) {
			CAP_INSTANCE = new Captain();
		} else {
			System.out.println("The existing captain will go for the coin toss.");
		}
		return CAP_INSTANCE;
	}

}
