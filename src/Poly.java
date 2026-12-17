import java.util.*;

class Plain{
	void fly() {
		
	}
	void land() {
		
	}
}
class Carp extends Plain{
	void fly() {
		System.out.print("carp fly");
	}
	void land() {
		System.out.print("carp land");
		
	}
	
}

class Grp extends Plain{
	void fly() {
		System.out.print("rpp fly");
	}
	void land() {
		System.out.print("rp land");
		
	}
}
class Helper {
	void mk (Plain pp) {
		pp.fly();
		pp.land();
	}
}


public class Poly {
	public static void main(String[] args) {
		Helper oh = new Helper();
		Plain kl = new Carp();
		Grp lk = new Grp();
		oh.mk(kl);
		oh.mk(lk);
		
		
		
	}

}
