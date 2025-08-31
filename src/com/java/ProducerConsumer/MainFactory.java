package com.java.ProducerConsumer;

public class MainFactory {

	public static void main(String[] args) {
		
		Factory f1 = new Factory();
		
		Producer p = new Producer(f1);
		
		Consumer c = new Consumer(f1);
		
		p.start();
		c.start();
		
	}

}
