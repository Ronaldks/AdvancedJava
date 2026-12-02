package padipppack;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ListCollectionDemo {

	public static void main(String[] args) {
		
		
		Set<Integer>setHash=new HashSet<Integer>();
		Set<Integer>setLinked=new LinkedHashSet<Integer>();
		Set<Integer>setTree=new TreeSet<Integer>();
		
		setHash.add(1);
		setHash.add(2);
		setHash.add(33);
		
		System.out.println("Sethash");
		for(Integer i: setHash) {
			System.out.println(i);
		}
		
		setLinked.add(1);
		setLinked.add(2);
		setLinked.add(33);
		
		System.out.println("SetLinked");
		for(Integer i: setLinked) {
			System.out.println(i);
		}
		
		setTree.add(33);
		setTree.add(1);
		setTree.add(2);
		
		System.out.println("set tree");
		for(Integer i:setTree) {
			System.out.println(i);
		}
	}

}
