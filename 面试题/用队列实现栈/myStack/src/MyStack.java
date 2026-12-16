import java.util.ArrayDeque;
import java.util.Queue;

/**
 * https://leetcode.cn/problems/implement-stack-using-queues/
 * 用队列实现栈
 * 用两个队列实现栈的push、pop、top、empty操作
 * 其中push操作入栈，pop操作出栈，top操作返回栈顶元素，empty操作判断栈是否为空
 *
 * @ClassName: MyStack
 * @Author: JacksonLee
 * @Date: 2026/12/16
 */
public class MyStack {

    Queue<Integer> queue1;
    Queue<Integer> queue2;

    public MyStack() {
        this.queue1 = new ArrayDeque<>();
        this.queue2 = new ArrayDeque<>();
    }

    public void push(int x) {
        if (!queue1.isEmpty()) {
            queue1.offer(x);
        } else if (!queue2.isEmpty()) {
            queue2.offer(x);
        } else {
            // 两个队列都为空的话默认queue1
            queue1.offer(x);
        }
    }

    public int pop() {
        if (empty()) {
            return -1;
        }

        if (!queue1.isEmpty()) {
            int n = queue1.size();
            for (int i = 0; i < n-1; i++) {
                queue2.offer(queue1.poll());
            }
            return queue1.poll();
        } else {
            int n = queue2.size();
            for (int i = 0; i < n-1; i++) {
                queue1.offer(queue2.poll());
            }
            return queue2.poll();
        }
    }

    public int top() {
        if (empty()) {
            return -1;
        }

        if (!queue1.isEmpty()) {
            int n = queue1.size();
            int val = 0;
            for (int i = 0; i < n; i++) {
                val = queue1.poll();
                queue2.offer(val);
            }
            return val;
        } else {
            int n = queue2.size();
            int val = 0;
            for (int i = 0; i < n; i++) {
                val = queue2.poll();
                queue1.offer(val);
            }
            return val;
        }
    }

    public boolean empty() {
        return queue1.isEmpty() && queue2.isEmpty();
    }
}
