import java.util.*;
//RunTimeException is unchecked excetion

class except extends Exception{
	@Override
	public String getMessage() {
		return "hey finr";
		
	}
}
class Details{
	
	int det()throws except {
		Scanner scan = new Scanner(System.in);
		try{int n1 = scan.nextInt();
		int n2 = scan.nextInt();
		int result = n1+n2;
		return result;
		}catch(Exception E) {
			throw new except();
			
		}
	}
	
}
class Excep{
	public static void main(String[] args) {
		Details d = new Details();
		try {
			int s = d.det();
			System.out.print(s);
		}catch(except e) {
			System.out.print(e.getMessage());
			
		}
	}
	
}