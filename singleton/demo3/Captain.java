package singleton.demo3;

public final class Captain {
	private Captain() {
		System.out.println("A new captain is elected.");
	}

	// To track the first-time creation
	private static boolean firstCall = true;

	// The static nested helper class
	private static class CaptainHolder {
		// This nested class is referenced after the getCaptainInstance() method is called.
		private static final Captain CAP_INSTANCE = new Captain();
	}

	public static Captain getCaptainInstance() {
		if (firstCall) {
			firstCall = false; // Set flag after first access
		} else {
			System.out.println("The existing captain will go for the coin toss.");
		}
		return CaptainHolder.CAP_INSTANCE;
	}

//	// Used only for an analysis of this model
//	public static void dummyMethod() {
//		System.out.println("It is a dummy method.");
//	}
	
//	   // The following code block is added to discuss Q2.1
//	   public class CaptainDerived extends Captain
//	   {
//	    // Some other code, if any
//	   }

}
