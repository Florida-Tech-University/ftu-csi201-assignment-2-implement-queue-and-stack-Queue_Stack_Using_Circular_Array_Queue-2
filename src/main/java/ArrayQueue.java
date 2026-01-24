import java.util.Objects;

public class StackUsingQueue<E> {

    private final ArrayQueue<E> queue;

    public StackUsingQueue(int capacity) {
        queue = new ArrayQueue<>(capacity);
    }

    public int size() {
        return queue.size();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void push(E e) {
        Objects.requireNonNull(e, "Null elements are not supported.");

        if (queue.size() == queue.capacity())
            throw new IllegalStateException("Stack is full");

        
        queue.enqueue(e);

        
        int rotations = queue.size() - 1;
        for (int i = 0; i < rotations; i++) {
            queue.enqueue(queue.dequeue());
        }
    }

    public E pop() {
        return queue.dequeue(); 
    }

    public E top() {
        return queue.first();
    }
}
