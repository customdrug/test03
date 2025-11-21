package pl.kurs.task01.models;

import java.io.Serializable;
import java.util.*;

public class Wardrobe implements Iterable<Clothing>, Serializable {


    public Wardrobe() {
    }

    private Node head;

    private static class Node implements Serializable {
        Clothing value;
        Node next;

        public Node(Clothing value) {
            this.value = value;
        }
    }

    private void addNode(Clothing e) {
        Node n = new Node(e);
        n.next = head;
        head = n;
    }

    public final void addClothing(Clothing... clothing) {
        for (Clothing c : clothing)
            addNode(c);
    }


    public List<Clothing> getClothes() {
        List<Clothing> result = new ArrayList<>();
        for (Clothing e : this) {
            result.add(e);
        }
        return result;
    }


    @Override
    public Iterator<Clothing> iterator() {
        return new Iterator<>() {
            private Node current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public Clothing next() {
                if (current == null)
                    throw new NoSuchElementException();
                Clothing value = current.value;
                current = current.next;
                return value;
            }
        };
    }
}