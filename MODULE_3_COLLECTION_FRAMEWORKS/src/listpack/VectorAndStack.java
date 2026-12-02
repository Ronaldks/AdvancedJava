package listpack;

import java.util.Stack;

public class VectorAndStack {

	public static void main(String[] args) {
		
		Stack<Integer> stack=new Stack<Integer>();
		
		stack.add(1);
		stack.add(2);
		stack.add(3);
		stack.push(40);
		stack.add(0, 67);
		
		System.out.println(stack);
		
		stack.pop();
		System.out.println(stack.empty());
		System.out.println(stack.isEmpty());
		System.out.println(stack.search(11));
		System.out.println(stack);
		System.out.println(stack.indexOf(1));
		System.out.println(stack.search(1));
		
	}

}
