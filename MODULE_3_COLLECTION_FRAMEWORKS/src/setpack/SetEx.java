package setpack;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetEx {

	public static void main(String[] args) {
		
//		Set<Integer> set=new HashSet<Integer>();
//		set.add(1);
//		set.add(2);
//		set.add(10);
//		set.add(3);
//		set.add(4);
//		
//		System.out.println(set);
//		System.out.println(set.size());
//		
//		
//		Set<Integer> sett=new LinkedHashSet<Integer>();
//		sett.add(1);
//		sett.add(2);
//		sett.add(10);
//		sett.add(3);
//		sett.add(4);
//		set.add(1);
//		
//		System.out.println(sett);
//		System.out.println(sett.size());
		
		
		TreeSet<Integer> settt=new TreeSet<Integer>();
		settt.add(1);
		settt.add(2);
		settt.add(10);
		settt.add(3);
		settt.add(4);
		settt.add(1);
		
//		System.out.println(settt);
//		System.out.println(settt.size());
//		System.out.println(settt.first());
//		System.out.println(settt.last());
//		System.out.println(settt.higher(5));
//		System.out.println(settt.ceiling(20));
//		System.out.println(settt.floor(5));
		
		
//		for(Integer x:settt) {
//			System.out.println(x);
//		}
		settt.forEach(num->System.out.println(num)); //used this lambda defintio if no conditions 
		
		
		settt.forEach(num->{   //use this method to use multiple conditons
		if(num%2==0) {
			System.out.println(num);
		}
		});  //for each with lambda
		//settt.forEach(System.out::println);  //for  each with method refenrce
		
		
	}

}

//set does not support duplicates
//hashset does not maintain a insertion order
//allows to store null value
//internally uses hashing algorithms

//linked hashset does not maintain insertion order
//allows to store one null value


//tree set sorted order
//null value not allowed


