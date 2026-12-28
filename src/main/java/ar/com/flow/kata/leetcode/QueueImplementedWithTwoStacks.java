package ar.com.flow.kata.leetcode;

import java.util.Stack;

public class QueueImplementedWithTwoStacks implements IntQueue {
    private Stack<Integer> tempStack = new Stack<>();
    private Stack<Integer> queueStack = new Stack<>();

    public void push(Integer element) {
        while (!queueStack.isEmpty()) {
            tempStack.push(queueStack.pop());
        }
        tempStack.push(element);
        while (!tempStack.isEmpty()) {
            queueStack.push(tempStack.pop());
        }
    }

    public Integer pop() {
        return queueStack.pop();
    }

    public Integer peek() {
        return queueStack.peek();
    }

    public boolean empty() {
        return queueStack.isEmpty();
    }
}
