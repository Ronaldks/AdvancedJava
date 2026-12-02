package exceptionhandling;

public class ExceptionHandlingDemo {

	public static void main(String[] args) {
//		System.out.println("lets do a problem");
//		
//		try {
//			
//		
//		int num=20;
//		int n=0;
//		System.out.println("Out: "+num/n);
//		}catch(Exception e) {
//			System.out.println("exception handled: "+e);
//			e.printStackTrace();
//		}
//		
//		System.out.println("DONE!!!");
		
		
		///array index out of bound exception handling
		
		System.out.println("Handling the array index exception!!!!!");
		
		try {
			int[] arr= {1,2,3,4,5,6};
			arr[7]=21;
			for(int x:arr) {
				System.out.println(x+" ");
			}
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Array index exception handled: "+e);
			e.printStackTrace();
		}
		System.out.println("DONEEEE");
		
	}

}
