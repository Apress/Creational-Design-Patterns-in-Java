package singleton.demo1.client;

// import singleton.demo1.Captain; // The synchronized Captain
import singleton.demo1.qa2q1.Captain; // The non-synchronized Captain

class ExecuteTask implements Runnable {
	@Override
	public void run() {
		Captain captain = Captain.getCaptainInstance();
	}
}

class SPDemo1Q2_1ThreadClient {
	public static void main(String[] args) {
		System.out.println("Selecting a captain for your team.");
		verifyMultithreadedEnvironmentAgain();
	}

	private static void verifyMultithreadedEnvironmentAgain() {
		Thread task1 = new Thread(new ExecuteTask());
		Thread task2 = new Thread(new ExecuteTask());
		task1.start();
		task2.start();
	}
}