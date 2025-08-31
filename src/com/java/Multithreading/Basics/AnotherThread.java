package com.java.Multithreading.Basics;

public class AnotherThread extends Thread {
	
	public void run() {
		
		for (int i=5; i>=1; i--) {
			System.out.println(i*i);
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
	}

}
