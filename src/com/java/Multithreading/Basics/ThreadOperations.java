package com.java.Multithreading.Basics;

class UserThread extends Thread {
	
	public void run() {
		System.out.println("This is user defined thread");
	}
}

public class ThreadOperations {
	
	public static void main(String[] args) {
		
		System.out.println("Thread started...");
		
		int x = 65 + 45;
		System.out.println(x);
		
		Thread t = Thread.currentThread();
		String threadName = t.getName();
		System.out.println("Current running thread is " + threadName);
		
		t.setName("MyMainThread");
		System.out.println(t.getName());
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		
		System.out.println(t.getId());
		
		System.out.println("Thread ended...");

		//starting user defined thread
		UserThread thread = new UserThread();
		thread.start();
		
	}

}
