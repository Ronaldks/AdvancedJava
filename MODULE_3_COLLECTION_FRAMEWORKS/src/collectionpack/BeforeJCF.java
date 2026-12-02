package collectionpack;
import java.util.Hashtable;
import java.util.Vector;



public class BeforeJCF {

	public static void main(String[] args) {
		
		int[] arr=new int[] {1,2,3,4};
		
		Vector v=new Vector();
		
		Hashtable<Integer, String> h =new Hashtable();
		
		
		//vector element insertion
		v.addElement(1);
		v.addElement(2);
		
		//hashtable element insertion
		h.put(1, "Ronald");
		h.put(2, "jithu");
		
		//accessing element from the array
		System.out.println(arr[3]);
		
		//accessing element form the vector
		System.out.println(v.elementAt(0));
		
		//accessing element from the hashtable
		System.out.println(h.get(1));
		
		
		
		
	}

}
