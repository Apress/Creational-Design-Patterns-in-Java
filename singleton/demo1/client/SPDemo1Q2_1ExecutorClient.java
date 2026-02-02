package singleton.demo1.client;

// import singleton.demo1.Captain; // The synchronized Captain
import singleton.demo1.qa2q1.Captain; // The non-synchronized Captain

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class SPDemo1Q2_1ExecutorClient {

	public static void main(String[] args) {
		System.out.println("Selecting a captain for your team.");
		verifyMultithreadedEnvironment();
	}

	private static void verifyMultithreadedEnvironment() {
		// Testing in a multithreaded environment
		ExecutorService executor = Executors.newFixedThreadPool(2);

		Runnable task = () -> {
			Captain captain = Captain.getCaptainInstance();
		};
		executor.submit(task);
		executor.submit(task);
		executor.shutdown();
		try {
			executor.awaitTermination(5, TimeUnit.SECONDS);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Both tasks have finished execution.");
	}

}
