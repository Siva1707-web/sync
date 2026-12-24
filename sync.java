import java.io.*;

class Vehicle {
	public synchronized void car(String msg) {
	
	try {
		for(int i = 0; i <= 10; i++) {
			System.out.println(msg);
			Thread.sleep(1000);
		}
	}
	catch(InterruptedException ex) {}
	}
}

class person1 extends Thread {
	public Vehicle v1;

	public void run() {
		v1.car("Trying to start the car...");
	}
}

class person2 extends Thread {
	public Vehicle v1;

	public void run() {
		v1.car("Stopping a car...");
	}
}

class sync {
	public static void main(String[] args) {
		Vehicle obj = new Vehicle();
		person1 p1 = new person1();
		person2 p2 = new person2();

		p1.v1 = obj;
		p2.v1 = obj;

		p1.start();
		p2.start();
	}
}