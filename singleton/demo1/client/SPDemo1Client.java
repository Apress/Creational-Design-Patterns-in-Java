package singleton.demo1.client;

import singleton.demo1.Captain;

class SPDemo1Client {

	public static void main(String[] args) {
		System.out.println("Selecting a captain for your team.");
		// Captain captain=new Captain(); // Error
		createOrUseCaptain();
	}

	private static void createOrUseCaptain() {
		Captain captain1 = Captain.getCaptainInstance();
		//System.out.println("Trying to involve another captain.");
		Captain captain2 = Captain.getCaptainInstance();
//		// Verifies that both references point to the same instance [Used in the analysis]
//		if (captain1 == captain2) {
//			System.out.println("Only one captain is created in this application.");
//		}
	}
}

