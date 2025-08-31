package com.java.ProducerConsumer;

public class Factory {
	
	int n;
	boolean f = false;
	
	//f:false, chance:producer
	//f:true, chance:consumer
	
	synchronized public void produce_item(int n) {
		
		if (f) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		this.n = n;
		System.out.println("Produced: " + this.n);
		f = true;
		notify();
		
	}
	
	synchronized public int consume_item()  {
		
		if (!f) {
			try {
				wait();
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
		System.out.println("Consumed: " + this.n);
		f = false;
		notify();
		return this.n;
	}

}
