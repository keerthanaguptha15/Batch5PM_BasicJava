package stack1;

import java.util.Stack;

public class StackA {

	public static void main(String[] args)
	{
		
		Stack S=new Stack();
		
		S.push("neha");
		S.push(1563);
		S.push(true);
		S.push("city");
		S.push(false);
		S.push("hai");
		S.push(345627L);
		S.push("Parrot");
		
				System.out.println(S);
				S.pop();
				System.out.println(S);
				System.out.println(S.firstElement());
				System.out.println(S.lastElement());
				System.out.println(S.peek());
				
				
				
	}

}
