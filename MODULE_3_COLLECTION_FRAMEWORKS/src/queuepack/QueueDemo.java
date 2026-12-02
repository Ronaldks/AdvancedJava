package queuepack;

import java.util.Queue;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.ArrayDeque;
import java.util.Deque;

public class QueueDemo {

	public static void main(String[] args) {

//		Queue<String> queue=new LinkedList<String>();
//		
//		queue.add("rani");
//		queue.add("jithu");
//		queue.add("campbel");
//		queue.add("ronald");
//		queue.add("vinu");
//		
//		System.out.println(queue);
//		System.out.println(queue.peek());  //fetch but dont remove
//		System.out.println(queue.poll());  //fetch but not remove
//		
//		System.out.println();
//		queue.forEach(name -> System.out.println(name));

		Deque<String> queuee = new ArrayDeque<String>();

		queuee.add("ronald");
		queuee.add("jithu");
		queuee.addLast("rrrr");
		queuee.add("campbel");
		queuee.add("alan");
		queuee.add("ajith");

		System.out.println(queuee);
		System.out.println(queuee.peek()); // fetch but dont remove
		System.out.println(queuee.poll()); // fetch but not remove

		System.out.println();
		queuee.forEach(name -> System.out.println(name));
		queuee.offerFirst("eeee");
		System.out.println(queuee);
	}

}
