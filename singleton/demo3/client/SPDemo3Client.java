package singleton.demo3.client;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import singleton.demo3.Captain;

class SPDemo3Client {

	public static void main(String[] args) {
		System.out.println("Selecting a captain for your team.");
		createOrUseCaptain();
		// verifyMultithreadedEnvironment();
		
//		// The following section is used for an analysis
//		System.out.println("Selecting a captain for your team.");
//	    Captain.dummyMethod();
	}

	private static void createOrUseCaptain() {
		Captain captain1 = Captain.getCaptainInstance();
		Captain captain2 = Captain.getCaptainInstance();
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