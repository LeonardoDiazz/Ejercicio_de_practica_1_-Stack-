public class MyStack {
    private char[] elements;
    private int top;
    private int size;

    public MyStack(int size) {
        this.size = size;
        elements = new char[size];
        top = -1;
    }

    public void push(char c) {
        if (top < size - 1) {
            elements[++top] = c;
        }
    }

    public char pop() {
        if (top >= 0) {
            return elements[top--];
        }
        return '\0';
    }

    public boolean isEmpty() {
        return top == -1;
    }
}
