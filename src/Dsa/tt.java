package Dsa;



class uiu extends Thread{
	@Override
	public void run() {
		for(int i = 0; i<5; i++) {
			
			System.out.print(i);		}
	}
	
	
}

public class tt {

	
public static void main(String[] args) {
	
	
	uiu d = new uiu();
	d.start();
	
	for(int i = 0; i<5; i++) {
		System.out.print(i);
	}
	
	
	
	
		
	}

}


