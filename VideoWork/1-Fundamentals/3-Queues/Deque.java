import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Deque<Item> implements Iterable<Item> {
    private Node<Item> first;
    private Node<Item> last;
    private int n;

    // linked list class
    private static class Node<Item> {
        private Item item;
        private Node<Item> prior;
        private Node<Item> next;
    }

    // construct an empty deque
    public Deque() {
        first = null;
        last = null;
        n = 0;
    }

    // is the deque empty?
    public boolean isEmpty() {
        return first == null;
    }

    // return the number of items on the deque
    public int size() {
        return n;
    }

    // add the item to the front
    public void addFirst(Item item) {
        if (item == null)
            throw new IllegalArgumentException("ERROR:[not permitted null]");
        Node<Item> oldfirst = first;
        first = new Node<Item>();
        if (last == null)
            last = first;
        first.item = item;
        first.prior = null;
        first.next = oldfirst;
        if (oldfirst != null)
            oldfirst.prior = first;
        n++;
    }

    //add the item to the back
    public void addLast(Item item) {
        if (item == null)
            throw new IllegalArgumentException("ERROR:[not permitted null]");
        Node<Item> oldlast = last;
        last = new Node<Item>();
        if (first == null)
            first = last;
        last.item = item;
        last.prior = oldlast;
        last.next = null;
        if (oldlast != null)
            oldlast.next = last;
        n++;
    }

    // remove and return the item from the front
    public Item removeFirst() {
        if (isEmpty())
            throw new NoSuchElementException("ERROR:[DeQue is empty]");
        Item item = first.item;
        first = first.next;
        if (first != null)
            first.prior = null;
        else
            last = null;
        n--;
        return item;
    }

    // remove and return the item from the back
    public Item removeLast() {
        if (isEmpty())
            throw new NoSuchElementException("ERROR:[DeQue is empty]");
        Item item = last.item;
        last = last.prior;
        if (last != null)
            last.next = null;
        else
            first = null;
        n--;
        return item;
    }

    // return an iterator over items in order from front to back
    public Iterator<Item> iterator() {
        return new LinkedIterator(first);
    }

    private class LinkedIterator implements Iterator<Item> {
        private Node<Item> current;

        public LinkedIterator(Node<Item> first) {
            current = first;
        }

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public Item next() {
            if (!hasNext())
                throw new NoSuchElementException("ERROR:[Iterator finished]");
            Item item = current.item;
            current = current.next;
            return item;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("ERROR:[unrecommended remove()]");
        }
    }

    // unit testing (required)
    public static void main(String[] args) {
        Deque<String> deque = new Deque<String>();
        while (!StdIn.isEmpty()) {
            String item = StdIn.readString();
            if (!item.equals("-"))
                deque.addLast(item);
            else if (!deque.isEmpty())
                StdOut.print(deque.removeLast() + " ");
        }
        StdOut.println("(" + deque.size() + " left on queue)");
        for (String item : deque) {
            StdOut.print(item + " ");
        }
    }
}
