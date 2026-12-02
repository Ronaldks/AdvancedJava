package varargsandconcurrency;

public class VarargsExample {
	
	public static void printNumbers(int...numbers) {
		for(int num:numbers) {
			System.out.println(num+" ");
		}
		System.out.println();
	}
		
	
	
	
	public static void main(String[] args) {
		printNumbers(1,2,3);
		printNumbers(10,20,30,40,50);
	}

}
