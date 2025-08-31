package com.java.ProducerConsumer;

public class Producer extends Thread {
	
	Factory f;
	
	Producer(Factory f) {
		this.f =f;
	}
	
	public void run() {
		
		int i = 1;
		
		while (true) {
			this.f.produce_item(i);
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			i++;
		}
		
	}

}
