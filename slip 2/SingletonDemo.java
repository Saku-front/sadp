package Slip2;

public class SingletonDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Runnable task = () -> {
			Singleton singleton = Singleton.getInstance();
			singleton.showMessage();
		};

		// Starting 5 threads
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		Thread t3 = new Thread(task);
		Thread t4 = new Thread(task);
		Thread t5 = new Thread(task);

		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();


	}

}
