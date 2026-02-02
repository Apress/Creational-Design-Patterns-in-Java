package singleton.demo2;

public final class Captain {

	private static final Captain CAP_INSTANCE = new Captain();

	// The private constructor prevents the use of "new" outside of this class
	private Captain() {
		System.out.println("A new captain is elected.");
	}

	public static Captain getCaptainInstance() {
		System.out.println("The existing captain will go for the coin toss.");
		return CAP_INSTANCE;
	}

	// Used only for an analysis of this model
	public static void dummyMethod() {
		System.out.println("It is a dummy method.");
	}
}
