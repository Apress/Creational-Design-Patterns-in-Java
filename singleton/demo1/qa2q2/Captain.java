package singleton.demo1.qa2q2;

// public final class Captain {  // Used in Demo1

public class Captain {   // Used in Q2.2

	private static Captain CAP_INSTANCE;

	// The private constructor prevents the use of "new" outside of this class itself
	private Captain() {
		System.out.println(" A new captain is elected.");
	}

	public static synchronized Captain getCaptainInstance() {
		// Lazy initialization
		if (CAP_INSTANCE == null) {
			CAP_INSTANCE = new Captain();
		} else {
			System.out.println("The existing captain will go for the coin toss.");
		}
		return CAP_INSTANCE;
	}

	// The following code block is added to discuss Q2.2
	public class CaptainDerived extends Captain {
		// Some other code, if any
	}
}
