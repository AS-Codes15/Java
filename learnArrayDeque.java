import java.util.ArrayDeque;
public class learnArrayDeque {
    public static void main(String[] args) {

        // stack using arraydeque
       /* 
        ArrayDeque<Integer> stack=new ArrayDeque<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println(stack);

        System.out.println(stack.pop());
        System.out.println(stack);
        */

        // queue using arraydeque

        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.offer(1);
        q.offer(2);
        q.offer(3);

        System.out.println(q);

        System.out.println(q.poll());
        System.out.println(q);

        System.out.println(q.peek());
        



;    }
}
