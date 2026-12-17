package Dsa;
import java.util.*;

public class drone {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n1 = scan.nextInt();
		int n2 = scan.nextInt();
		long[][] grid = new long[n1][n2];
		for(int i = 0; i<grid.length; i++) {
			for(int j = 0; j<grid[i].length; j++) {
				grid[i][j] = scan.nextInt();
			}
		}
		int mod = scan.nextInt();
		
		long[][] dp = new long[n1][n2];
		for(int i = 0; i<dp.length; i++) {
			for(int j = 0; j<dp[i].length; j++) {
				if(grid[i][j] == 1) {
					dp[i][j] = 0;
				}else if(i == 0 && j == 0) {
					dp[i][j] = 1;
				}else {
					long a = 0;
					long b = 0;
					if(i>0) {
						a = dp[i-1][j];
					}
					if(j>0) {
						b = dp[i][j-1];
					}
					dp[i][j] = (a + b) % mod;
				}
			}
		}
	}

}
