package accentur;
import java.util.*;
class Producer extends Thread{
	Buffer b ;
	Producer(Buffer b){
		this.b = b;
	}
	@Override
	public void run () {
		for(int i=1; i<5;i++) {
			b.produce(i);

            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
            }
		}
		
	}
	
	
}
class Consumer extends Thread{
	Buffer b;
	Consumer(Buffer b){
		this.b = b;
	}
	
	@Override
	public void run() {
		for(int i=1; i<5;i++) {
			b.consumer(i);

            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
            }
		}
		
		
	}
	
}
class Buffer {
	int item ;
	boolean available = false;
	
	
	synchronized void produce(int value) {
		while(available) {
			 try {
	                wait();
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
			
		}
		item = value;
		available = true;
		System.out.println("produced" + " "+ value);
		try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
        }
		notify();
		
	}
	
	synchronized void consumer(int value) {
		while(!available) {
			 try {
	                wait();
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
			
		}
		item = value;
		available = false;
		System.out.println("consumed"+" "+value);
		try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
        }
		notify();
	}
	
	
}






public class Produce {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Buffer b = new Buffer();
		Producer p = new Producer(b);
		Consumer c = new Consumer(b);
		p.start();
		c.start();
		
		
	}

}
