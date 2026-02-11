package csc450_module_8_portfolio_project;

public class CounterApp {
	private static final Object lock = new Object();
    private static boolean reachedTwenty = false;
	
	public static void main(String[] args) {
		Thread countUp = new Thread(() -> {
            synchronized (lock) {
                for (int i = 0; i <= 20; i++) {
                    System.out.println("Counting Up: " + i);
                    try {
                        Thread.sleep(200);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                reachedTwenty = true;
                lock.notify();
            }
        });

        Thread countDown = new Thread(() -> {
            synchronized (lock) {
                while (!reachedTwenty) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                for (int i = 20; i >= 0; i--) {
                    System.out.println("Counting Down: " + i);
                    try {
                        Thread.sleep(200);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        });

        countDown.start();
        countUp.start();
	}

}
