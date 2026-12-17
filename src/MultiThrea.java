import java.util.*;

class Man extends Thread{
	public void run() {
		for(int i=0; i<5;i++) {
			System.out.println("child thread"+ i);
			
		}
	}
	
}


public class MultiThrea {
	public static void main(String[] args) {
		Man t = new Man();
		t.start();
		for (int i = 1; i <= 5; i++) {
            System.out.println("Main Thread : " + i);
        }
		
	}
	

}

