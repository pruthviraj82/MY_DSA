import java.util.*;


class Festival{
	private int pid;
	private String pname;
	private int ppri;
	private int pr ;
	private String pb;
	private int pd;
	
	@Override
	public String toString() {
		return "Festival [pid=" + pid + ", pname=" + pname + ", ppri=" + ppri + ", pr=" + pr + ", pb=" + pb + ", pd="
				+ pd + "]";
	}

	Festival(int pid,String pname,int ppri,int pr,String pb,int pd){
		this.pid = pid;
		this.pname = pname;
		this.ppri = ppri;
		this.pr = pr;
		this.pb = pb;
		this.pd = pd;
	}

	public int getPpri() {
		return ppri;
	}

	public void setPpri(int ppri) {
		this.ppri = ppri;
	}

	public int getPr() {
		return pr;
	}

	public void setPr(int pr) {
		this.pr = pr;
	}
	
}
public class T3 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		LinkedList<Festival> ls = new LinkedList<Festival>();
		int n = scan.nextInt();
		scan.nextLine();
		for(int i=1; i<=n;i++) {
			String s = scan.nextLine().trim();
			String[] arr = s.split(",");
			int pid = Integer.parseInt(arr[0]);
			int ppri = Integer.parseInt(arr[2]);
			int pr = Integer.parseInt(arr[3]);
			int pd = Integer.parseInt(arr[5]);
			ls.add(new Festival(pid,arr[1],ppri,pr,arr[4],pd));
			
			
		}
		int m = scan.nextInt();
		if(m==1) {
			Collections.sort(ls,(a,b)->{
				return a.getPpri()-b.getPpri();
			}
			
			
			);
			for(Festival ml :ls) {
				System.out.println(ml);
			}
			
			
		}
	}

}
