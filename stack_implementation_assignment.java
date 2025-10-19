import java.util.Arrays;
import java.util.EmptyStackException;

public class Tester {
    public static void main(String[] args) {
        StackArray<Double> stack = new StackArray<>(3);

        // Push double values
        stack.push(10.5);
        stack.push(20.25);
        stack.push(30.75);
        stack.push(40.0);

        System.out.println("Original Stack:");
        stack.display();

        // Peek top element
        System.out.println("Top element: " + stack.peek());

        // Pop element
        System.out.println("Popped element: " + stack.pop());

        System.out.println("\nStack after popping one element:");
        stack.display();

        // Contains check
        System.out.println("Is 20.25 in stack? " + stack.contains(20.25));
        System.out.println("Is 100.0 in stack? " + stack.contains(100.0));

        // Print current size
        stack.printSize();

        // Clear stack
        stack.clear();
        System.out.println("\nStack cleared. Is it empty? " + stack.isEmpty());
    }
}


class StackArray<T> {
    public static final int DEFAULT_CAPACITY = 2;
    public int count;
    public T[] elements;

    @SuppressWarnings("unchecked")
    public StackArray() {
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public StackArray(int initialCapacity) {
        count = 0;
        elements = (T[]) (new Object[initialCapacity]);
    }

    public int size() {
        return count;
    }

    public void push(T element) {
        if (size() == elements.length)
            expand();
        elements[count] = element;
        count++;
    }

    public T pop() {
        if (isEmpty())
            throw new EmptyStackException();
        T result = elements[--count];
        elements[count] = null;
        return result;
    }

    public T peek() {
        if (isEmpty())
            throw new EmptyStackException();
        return elements[count - 1];
    }

    public boolean isEmpty() {


        return count == 0;
    }

    public void expand() {
        elements = Arrays.copyOf(elements, elements.length * 2);
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("[Stack is empty]");
            return;
        }
        System.out.println("Elements of the stack:");
        for (int i = 0; i < count; i++) {
            System.out.println(elements[i]);
        }
    }

    public boolean contains(T element) {
        for (int i = 0; i < count; i++) {
            if (elements[i].equals(element))
                return true;
        }
        return false;
    }

    public void clear() {
        for (int i = 0; i < count; i++) {
            elements[i] = null;
        }
        count = 0;
    }

    public T[] toArray() {
        return Arrays.copyOf(elements, count);
    }

    public void printSize() {
        System.out.println("Stack size: " + count);
    }
}
