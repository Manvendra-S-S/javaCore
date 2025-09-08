package com.pg.sports.reward.multitherading;

//*************wait() and notify() must be called on the object used for locking, NOT on the thread.

//Behavior of lock.notify()  : Waking Up a Waiting Thread:

//When lock.notify() is called, one of the threads currently waiting on the lock (via lock.wait()) is chosen and moved to the ready state (not running yet).
//If no thread is waiting, lock.notify() has no effect.
//Current Thread Continues Execution:

//Once the current thread exits the synchronized block and releases the lock, the thread that was notified (i.e., waiting) can acquire the lock and start executing.
//✅ Simple Analogy:
//Imagine two people want to speak at a mic (one at a time):
//Person A has the mic and says: “Next person can come” (notify())
//Person B hears it, stands up, but can only speak when Person A leaves the mic (releases the lock)


public class _4ImpOneToTenUsing2Threads {
	static Object object = new Object();
	static int min = 1;
	static int max = 10;

	public static void main(String[] args) throws InterruptedException {

		Thread t1 = new Thread(() -> {
			while (min < max) {
				synchronized (object) {
					if (min % 2 != 0) {
						System.out.println(Thread.currentThread().getName() + "::" + min);
						min++;
						object.notify();//when min is 9 it calls other thread 
						try {
							object.wait();//it waits after notifying by other thread for value 10 but as condition fails , flow never comes back : 
//							:"In this case, it's not a classical deadlock, but a case of unnotified wait or starvation, where one thread is stuck indefinitely because no one calls notify() on its behalf."
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
				}
			}
		});

		Thread t2 = new Thread(() -> {
			while (min < max) {
				synchronized (object) {
					if (min % 2 == 0) {
						System.out.println(Thread.currentThread().getName() + "::" + min);
						min++;
						object.notify();
						try {
							object.wait();
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
				}
			}
		});
		t1.start();
		t2.start();
		  t1.join(3000);
		   t2.join(3000);
		    if (t1.isAlive() || t2.isAlive()) {
		        System.out.println("⚠️ Deadlock Detected: One or both threads are still waiting."+t1.getName()+t1.isAlive()+t2.getName()+t2.isAlive());//to avoid deadlock 
		    } else {
		        System.out.println("✅ Execution Completed Successfully");
		    }
	}
}
