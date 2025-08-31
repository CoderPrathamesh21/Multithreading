package com.java.Multithreading.Basics;

public class MyThread implements Runnable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MyThread t = new MyThread();
		
		Thread t1 = new Thread(t);
		
		AnotherThread t2 = new AnotherThread();
		
		t1.start();
		t2.start();
	}

	@Override
	public void run() {
		
		for (int i=1; i<= 5; i++) {
			System.out.println("Value of i is: " + i);
			
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
		
	}

}
