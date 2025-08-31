package com.java.ProducerConsumer;

public class Consumer extends Thread {
	
	Factory f;
	
	Consumer(Factory f) {
		this.f = f;
	}
	
	public void run() {
		
		while (true) {
			this.f.consume_item();
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
	}

}
