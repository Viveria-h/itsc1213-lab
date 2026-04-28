public class LinkedListQueue<T> extends AQueue<T> {

    @Override
    public void push(T element) {
        Node<T> newNode = new Node<>(element);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.setPrev(tail);
            tail.setNext(newNode);
            tail = newNode;
        }
    }

    @Override
    public T pop() {
        if (head == null) {
            return null;
        }

        T value = head.getElement();
        head = head.getNext();

        if (head != null) {
            head.setPrev(null);
        } else {
            tail = null;
        }

        return value;
    }

    @Override
    public void display() {
        Node<T> current = head;

        while (current != null) {
            System.out.println(current);
            current = current.getNext();
        }
    }
}